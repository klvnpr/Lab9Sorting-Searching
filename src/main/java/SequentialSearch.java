// Step 03
public class SequentialSearch extends Searcher {
    @Override
    public int search(int[] data, int target) {
        comparisons = 0;
        for (int i = 0; i < data.length; i++) {
            comparisons++;
            if (data[i] == target) return i;
        }
        return -1;
    }
}
