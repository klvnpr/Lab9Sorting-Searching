// Step 07: measure times
public class Timer {
    private long sink;   // prevents Java from optimizing the searches away

    public double measureNs(Searcher searcher, int[] data, int target, int repetitions) {
        long start = 0;
        // The first round is a warm-up; only the second one is measured
        for (int round = 0; round < 2; round++) {
            start = System.nanoTime();
            for (int i = 0; i < repetitions; i++) {
                sink += searcher.search(data, target);
            }
        }
        return (System.nanoTime() - start) / (double) repetitions;
    }

    public long getSink() {
        return sink;
    }
}
