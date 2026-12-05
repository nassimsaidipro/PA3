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
 */
public class APQ<K extends Comparable<K>, V> {

    private Heap<K, V> heap;

    /** Creates an empty APQ in the given mode. */
    public APQ(Mode mode) {
        heap = new Heap<>(mode);
    }

    /** Creates an empty APQ in MIN mode. */
    public APQ() {
        this(Mode.MIN);
    }

    // ---------------------------------------------------------------- Person 1

    /** 1. Switches between MIN and MAX mode (rebuilds the heap bottom-up). */
    public void toggle() {
        heap.setMode(state() == Mode.MIN ? Mode.MAX : Mode.MIN);
    }

    /** 2. Removes and returns the entry with the smallest/largest key. Returns null if empty. */
    public APQEntry<K, V> removeTop() {
        return isEmpty() ? null : heap.removeAt(0);
    }

    /** 3. Inserts (k, v) and returns the new entry. */
    public APQEntry<K, V> insert(K k, V v) {
        if (k == null) {
            throw new IllegalArgumentException("Key must not be null");
        }
        return heap.insert(k, v);
    }

    /** 4. Returns (does not remove) the entry with the smallest/largest key. Returns null if empty. */
    public APQEntry<K, V> top() {
        return heap.top();
    }

    /** 5. Removes entry e from anywhere in the queue and returns it. */
    public APQEntry<K, V> remove(APQEntry<K, V> e) {
        validate(e);
        return heap.removeAt(e.getIndex());
    }

    /** 6. Sets e's key to k and returns the old key. */
    public K replaceKey(APQEntry<K, V> e, K k) {
        validate(e);
        if (k == null) {
            throw new IllegalArgumentException("Key must not be null");
        }
        K oldKey = e.getKey();
        e.setKey(k);
        heap.keyChanged(e.getIndex());
        return oldKey;
    }

    /** 7. Sets e's value to v and returns the old value. */
    public V replaceValue(APQEntry<K, V> e, V v) {
        validate(e);
        V oldValue = e.getValue();
        e.setValue(v);
        return oldValue;
    }

    /** 8. Returns the current mode (MIN or MAX). */
    public Mode state() {
        return heap.getMode();
    }

    /** 9. True if the queue has no entries. */
    public boolean isEmpty() {
        return heap.isEmpty();
    }

    /** 10. Number of entries in the queue. */
    public int size() {
        return heap.size();
    }

    private void validate(APQEntry<K, V> e) {
        if (e == null) {
            throw new IllegalArgumentException("Entry must not be null");
        }
        int index = e.getIndex();
        if (index < 0 || index >= size() || heap.get(index) != e) {
            throw new IllegalArgumentException("Entry does not belong to this queue");
        }
    }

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
