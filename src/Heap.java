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
 * OWNER: Person 1
 */
public class Heap<K extends Comparable<K>, V> {

    private static final int DEFAULT_CAPACITY = 4; // small on purpose so the demo triggers several resizes

    private APQEntry<K, V>[] data;
    private int size;
    private Mode mode;

    @SuppressWarnings("unchecked")
    public Heap(Mode mode) {
        data = (APQEntry<K, V>[]) new APQEntry<?, ?>[DEFAULT_CAPACITY];
        this.mode = mode;
    }

    // ---------------------------------------------------------------------
    // The ONLY place min vs max differs
    // ---------------------------------------------------------------------

    private boolean higherPriority(APQEntry<K, V> a, APQEntry<K, V> b) {
        int comparison = a.getKey().compareTo(b.getKey());
        return mode == Mode.MIN ? comparison < 0 : comparison > 0;
    }

    // ---------------------------------------------------------------------
    // Dynamic array
    // ---------------------------------------------------------------------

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

    private void swap(int i, int j) {
        APQEntry<K, V> entry = data[i];
        data[i] = data[j];
        data[j] = entry;
        data[i].setIndex(i);
        data[j].setIndex(j);
    }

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

    private void heapify() {
        for (int i = size / 2 - 1; i >= 0; i--) {
            downHeap(i);
        }
    }

    // ---------------------------------------------------------------------
    // Operations used by APQ
    // ---------------------------------------------------------------------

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

    public APQEntry<K, V> top() {
        return isEmpty() ? null : data[0];
    }

    public APQEntry<K, V> removeAt(int i) {
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException(i);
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

    public void keyChanged(int i) {
        if (i > 0 && higherPriority(data[i], data[(i - 1) / 2])) {
            upHeap(i);
        } else {
            downHeap(i);
        }
    }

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

    public APQEntry<K, V> get(int i) {
        return data[i];
    }

    // TODO (P2): void appendAll(Heap<K,V> other)       -> used by merge: copy other's entries to the end
    //                                                      (resize once if needed, fix their index fields),
    //                                                      then heapify() once. O(n + m)
}
