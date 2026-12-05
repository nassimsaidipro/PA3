/**
 * Advanced Priority Queue (APQ) ADT.
 *
 * Backed by ONE {@link Heap} whose mode can be flipped between MIN and MAX.
 * Entries are location-aware ({@link APQEntry} stores its array index), which
 * gives O(log n) remove(e) / replaceKey(e, k) and O(1) replaceValue(e, v).
 *
 * Every method that takes an entry must validate it belongs to THIS queue:
 * e != null, 0 <= e.index < size, and heap.get(e.index) == e.
 * Throw IllegalArgumentException otherwise.
 *
 * Methods throw UnsupportedOperationException until implemented.
 */
public class APQ<K extends Comparable<K>, V> {

    private Heap<K, V> heap;

    /** Creates an empty APQ in the given mode. */
    public APQ(Mode mode) {
        // TODO (P1)
        throw new UnsupportedOperationException("TODO");
    }

    /** Creates an empty APQ in MIN mode. */
    public APQ() {
        this(Mode.MIN);
    }

    // ---------------------------------------------------------------- Person 1

    /** 1. Switches between MIN and MAX mode (rebuilds the heap bottom-up). */
    public void toggle() {
        // TODO (P1): heap.setMode(opposite mode)  -> O(n)
        throw new UnsupportedOperationException("TODO");
    }

    /** 2. Removes and returns the entry with the smallest/largest key. Returns null if empty. */
    public APQEntry<K, V> removeTop() {
        // TODO (P1): heap.removeAt(0)  -> O(log n)
        throw new UnsupportedOperationException("TODO");
    }

    /** 3. Inserts (k, v) and returns the new entry. */
    public APQEntry<K, V> insert(K k, V v) {
        // TODO (P1): reject null key; heap.insert  -> O(log n) amortized
        throw new UnsupportedOperationException("TODO");
    }

    /** 4. Returns (does not remove) the entry with the smallest/largest key. Returns null if empty. */
    public APQEntry<K, V> top() {
        // TODO (P1)  -> O(1)
        throw new UnsupportedOperationException("TODO");
    }

    /** 5. Removes entry e from anywhere in the queue and returns it. */
    public APQEntry<K, V> remove(APQEntry<K, V> e) {
        // TODO (P1): validate(e); heap.removeAt(e.getIndex())  -> O(log n)
        throw new UnsupportedOperationException("TODO");
    }

    /** 6. Sets e's key to k and returns the old key. */
    public K replaceKey(APQEntry<K, V> e, K k) {
        // TODO (P1): validate(e); save old; set key; heap.keyChanged(index)  -> O(log n)
        throw new UnsupportedOperationException("TODO");
    }

    /** 7. Sets e's value to v and returns the old value. */
    public V replaceValue(APQEntry<K, V> e, V v) {
        // TODO (P1): validate(e); swap value. No heap fix needed (value does not affect order)  -> O(1)
        throw new UnsupportedOperationException("TODO");
    }

    /** 8. Returns the current mode (MIN or MAX). */
    public Mode state() {
        // TODO (P1)  -> O(1)
        throw new UnsupportedOperationException("TODO");
    }

    /** 9. True if the queue has no entries. */
    public boolean isEmpty() {
        // TODO (P1)  -> O(1)
        throw new UnsupportedOperationException("TODO");
    }

    /** 10. Number of entries in the queue. */
    public int size() {
        // TODO (P1)  -> O(1)
        throw new UnsupportedOperationException("TODO");
    }

    // TODO (P1): private void validate(APQEntry<K,V> e)  (see class comment)

    // ---------------------------------------------------------------- Person 2

    /**
     * 11. Returns the n-th entry in priority order (1-based: peekAt(1) == top())
     * without removing anything. Throws IndexOutOfBoundsException if n < 1 or n > size().
     *
     * Efficient approach (O(n log n) where n is the argument, independent of size()):
     * keep a small helper Heap (same mode) of candidate array positions, seeded with the root.
     * Repeat n times: pop the best candidate; push its two children. The n-th pop is the answer.
     * The main heap is never modified.
     */
    public APQEntry<K, V> peekAt(int n) {
        // TODO (P2)
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * 12. Moves all entries of other into this APQ. This APQ keeps its own mode.
     * other is left empty. Merging an APQ with itself must be rejected (IllegalArgumentException).
     *
     * Efficient approach: append other's array to ours, then heapify once -> O(n + m).
     * (Inserting one by one would be O((n + m) log(n + m)).)
     */
    public void merge(APQ<K, V> otherAPQ) {
        // TODO (P2): heap.appendAll(otherAPQ.heap); clear otherAPQ
        throw new UnsupportedOperationException("TODO");
    }

    // TODO (P2): toString() that prints the array contents, e.g. "MIN [(1,a), (3,c), (2,b)]" for the demo
}
