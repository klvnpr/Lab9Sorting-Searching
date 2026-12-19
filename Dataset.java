import java.util.Arrays;
import java.util.Random;

// Steps 01, 02 and 04: generate data, choose targets and sort
public class Dataset {
    private final int[] data;

    public Dataset(int n, Random random) {
        data = new int[n];
        for (int i = 0; i < n; i++) data[i] = i * 2;
        for (int i = n - 1; i > 0; i--) {          // Fisher-Yates shuffle
            int j = random.nextInt(i + 1);
            int temp = data[i];
            data[i] = data[j];
            data[j] = temp;
        }
    }

    public int[] getData() {
        return data;
    }

    // Order: first, middle, last, missing
    public int[] chooseTargets() {
        return new int[] {data[0], data[data.length / 2], data[data.length - 1], -1};
    }

    // Returns a copy, so the original is not modified
    public int[] sortedCopy() {
        int[] copy = data.clone();
        Arrays.sort(copy);
        return copy;
    }
}
