import java.io.IOException;
import java.io.PrintWriter;
import java.util.Locale;
import java.util.Random;

// Main class: runs the experiment. Step 08: interpret results
public class SearchBenchmark {
    private static final String[] TARGET_NAMES = {"first", "middle", "last", "missing"};

    public static void main(String[] args) throws IOException {
        int[] sizes = {1_000, 10_000, 100_000, 1_000_000};
        Random random = new Random(42);   // fixed seed: same data every run
        Searcher sequential = new SequentialSearch();
        Searcher binary = new BinarySearch();
        Timer timer = new Timer();

        try (PrintWriter csv = new PrintWriter("results.csv", "UTF-8")) {
            csv.println("n,target,value,seq_comparisons,bin_comparisons,seq_ns,bin_ns,sort_ms");

            for (int n : sizes) {
                Dataset dataset = new Dataset(n, random);
                int[] data = dataset.getData();
                int[] targets = dataset.chooseTargets();

                long start = System.nanoTime();
                int[] sorted = dataset.sortedCopy();
                double sortMs = (System.nanoTime() - start) / 1e6;

                System.out.printf("%n=== n = %,d  (sorting: %.3f ms) ===%n", n, sortMs);
                System.out.printf("%-12s %12s %10s %14s %12s%n",
                        "Target", "Seq. comp.", "Bin. comp.", "Seq. ns", "Bin. ns");

                double totalSeq = 0, totalBin = 0;
                for (int k = 0; k < targets.length; k++) {
                    int x = targets[k];

                    boolean foundSeq = sequential.search(data, x) >= 0;
                    long seqComp = sequential.getComparisons();
                    boolean foundBin = binary.search(sorted, x) >= 0;
                    long binComp = binary.getComparisons();
                    if (foundSeq != foundBin)
                        throw new IllegalStateException("Different results for " + x);

                    double seqNs = timer.measureNs(sequential, data, x, Math.max(200, 20_000_000 / n));
                    double binNs = timer.measureNs(binary, sorted, x, 1_000_000);
                    totalSeq += seqNs;
                    totalBin += binNs;

                    System.out.printf("%-12s %,12d %10d %,14.1f %12.1f%n",
                            TARGET_NAMES[k], seqComp, binComp, seqNs, binNs);
                    csv.printf(Locale.US, "%d,%s,%d,%d,%d,%.1f,%.1f,%.3f%n",
                            n, TARGET_NAMES[k], x, seqComp, binComp, seqNs, binNs, sortMs);
                }
                interpret(totalSeq / targets.length, totalBin / targets.length, sortMs);
            }
        }
        System.out.println("\nEvidence saved to results.csv (check: " + (timer.getSink() != 0) + ")");
    }

    private static void interpret(double seqNs, double binNs, double sortMs) {
        if (seqNs > binNs) {
            System.out.printf("Binary search was %,.1f times faster on average.%n", seqNs / binNs);
            System.out.printf("Sorting pays off after about %,.0f searches.%n",
                    Math.ceil(sortMs * 1e6 / (seqNs - binNs)));
        } else {
            System.out.println("Sequential search was not slower at this size.");
        }
    }
}
