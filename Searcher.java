// Common base for both strategies. Step 06: count comparisons
public abstract class Searcher {
    protected long comparisons;

    public abstract int search(int[] data, int target);

    public long getComparisons() {
        return comparisons;
    }
}
