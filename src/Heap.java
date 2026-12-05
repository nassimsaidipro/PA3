/**
 * ONE parameterized binary heap that works as a min-heap OR a max-heap,
 * depending on its {@link Mode}. Same code for both (assignment requirement).
 *
 * Storage: a plain Java array that we grow ourselves (extendable array).
 * NOT allowed: ArrayList, LinkedList, Vector, PriorityQueue, TreeMap, or any library heap/list/tree.
 *
 * Array layout (0-based):
 *   parent(i) = (i - 1) / 2
 *   left(i)   = 2i + 1
 *   right(i)  = 2i + 2
 *
 * Authors: Darwinsh Saint-Jean (40341644), Nassim Saidi (40345885)
 */
public class Heap<K extends Comparable<K>, V> {

    private static final int DEFAULT_CAPACITY = 4; // small on purpose so the demo triggers several resizes

    private APQEntry<K, V>[] data;
    private int size;
    private Mode mode;

    public Heap(Mode mode) {
        this(mode, DEFAULT_CAPACITY);
    }

    /** Creates a heap with a given starting capacity (used by APQ.peekAt for its helper heap). */
    @SuppressWarnings("unchecked")
    public Heap(Mode mode, int capacity) {
        data = (APQEntry<K, V>[]) new APQEntry<?, ?>[Math.max(1, capacity)];
        this.mode = mode;
    }

    // ---------------------------------------------------------------------
    // The ONLY place min vs max differs
    // ---------------------------------------------------------------------

    /** True if a must sit above b: smaller key in MIN mode, larger key in MAX mode. */
    private boolean higherPriority(APQEntry<K, V> a, APQEntry<K, V> b) {
        int comparison = a.getKey().compareTo(b.getKey());
        return mode == Mode.MIN ? comparison < 0 : comparison > 0;
    }

    // ---------------------------------------------------------------------
    // Dynamic array
    // ---------------------------------------------------------------------

    /** Copies the entries into a new array of the given capacity (the extendable array). O(n). */
    @SuppressWarnings("unchecked")
    private void resize(int newCapacity) {
        int oldCapacity = data.length;
        APQEntry<K, V>[] expanded = (APQEntry<K, V>[]) new APQEntry<?, ?>[newCapacity];
        System.arraycopy(data, 0, expanded, 0, size);
        data = expanded;
        System.out.println("[resize] " + oldCapacity + " -> " + newCapacity);
    }

    // ---------------------------------------------------------------------
    // Core heap helpers
    // ---------------------------------------------------------------------

    /** Swaps two slots and updates both entries' stored index. O(1). */
    private void swap(int i, int j) {
        APQEntry<K, V> entry = data[i];
        data[i] = data[j];
        data[j] = entry;
        data[i].setIndex(i);
        data[j].setIndex(j);
    }

    /** Moves the entry at i up while it beats its parent. O(log n). */
    private void upHeap(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (!higherPriority(data[i], data[parent])) {
                return;
            }
            swap(i, parent);
            i = parent;
        }
    }

    /** Moves the entry at i down, swapping with its better child, while that child beats it. O(log n). */
    private void downHeap(int i) {
        while (i < size / 2) {
            int child = 2 * i + 1;
            int right = child + 1;
            if (right < size && higherPriority(data[right], data[child])) {
                child = right;
            }
            if (!higherPriority(data[child], data[i])) {
                return;
            }
            swap(i, child);
            i = child;
        }
    }

    /** Bottom-up heap construction over the whole array. O(n). */
    private void heapify() {
        for (int i = size / 2 - 1; i >= 0; i--) {
            downHeap(i);
        }
    }

    // ---------------------------------------------------------------------
    // Operations used by APQ
    // ---------------------------------------------------------------------

    /** Adds a new entry at the end (extending the array if full) and up-heaps it. O(log n) amortized. */
    public APQEntry<K, V> insert(K key, V value) {
        if (size == data.length) {
            resize(data.length * 2);
        }
        int index = size++;
        APQEntry<K, V> entry = new APQEntry<>(key, value, index);
        data[index] = entry;
        upHeap(index);
        return entry;
    }

    /** Root entry, or null if empty. O(1). */
    public APQEntry<K, V> top() {
        return isEmpty() ? null : data[0];
    }

    /**
     * Removes the entry at index i: swaps it with the last entry, shrinks the heap, then
     * repairs position i with one up-heap or down-heap. The removed entry gets index -1. O(log n).
     */
    public APQEntry<K, V> removeAt(int i) {
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("Index " + i + ", size " + size);
        }
        int last = size - 1;
        APQEntry<K, V> removed = data[i];
        swap(i, last);
        data[last] = null;
        size--;
        removed.setIndex(-1);
        if (i < size) {
            keyChanged(i);
        }
        return removed;
    }

    /** Restores heap order after the key at i changed: up-heap if it now beats its parent, else down-heap. O(log n). */
    public void keyChanged(int i) {
        if (i > 0 && higherPriority(data[i], data[(i - 1) / 2])) {
            upHeap(i);
        } else {
            downHeap(i);
        }
    }

    /** Switches MIN/MAX and rebuilds the heap bottom-up. O(n). */
    public void setMode(Mode mode) {
        this.mode = mode;
        heapify();
    }

    public Mode getMode() {
        return mode;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    /** Raw access to slot i (no bounds check; callers check against size()). O(1). */
    public APQEntry<K, V> get(int i) {
        return data[i];
    }

    /**
     * Moves every entry of other to the end of this array, then rebuilds the heap once
     * bottom-up. other is left empty. O(n + m).
     */
    public void appendAll(Heap<K, V> other) {
        int total = size + other.size;
        if (total > data.length) {
            int capacity = data.length;
            while (capacity < total) {
                capacity *= 2;
            }
            resize(capacity);
        }
        for (int i = 0; i < other.size; i++) {
            data[size] = other.data[i];
            data[size].setIndex(size);
            size++;
            other.data[i] = null;
        }
        other.size = 0;
        heapify();
    }
}
