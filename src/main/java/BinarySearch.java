// Step 05: requires sorted data
public class BinarySearch extends Searcher {
    @Override
    public int search(int[] data, int target) {
        comparisons = 0;
        int low = 0, high = data.length - 1;
        while (low <= high) {
            int middle = low + (high - low) / 2;
            comparisons++;
            if (data[middle] == target) return middle;
            if (data[middle] < target) low = middle + 1;
            else high = middle - 1;
        }
        return -1;
    }
}
