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

    // TODO (P1): constructor Heap(Mode mode) -> allocate DEFAULT_CAPACITY array, size = 0
    //            (generic array: (APQEntry<K, V>[]) new APQEntry[DEFAULT_CAPACITY] with @SuppressWarnings("unchecked"))

    // ---------------------------------------------------------------------
    // The ONLY place min vs max differs
    // ---------------------------------------------------------------------

    // TODO (P1): boolean higherPriority(APQEntry a, APQEntry b)
    //            MIN mode: a.key < b.key   |   MAX mode: a.key > b.key
    //            Every comparison in this class must go through this method.

    // ---------------------------------------------------------------------
    // Dynamic array
    // ---------------------------------------------------------------------

    // TODO (P1): void resize(int newCapacity) -> copy into a new array (manual loop or System.arraycopy)
    //            Call with data.length * 2 when the array is full on insert.
    //            Print a line like "[resize] 4 -> 8" so the demo shows array extension.

    // ---------------------------------------------------------------------
    // Core heap helpers
    // ---------------------------------------------------------------------

    // TODO (P1): void swap(int i, int j)  -> swap entries AND update both entries' index fields

    // TODO (P1): void upHeap(int i)       -> bubble up while higherPriority(data[i], data[parent(i)])

    // TODO (P1): void downHeap(int i)     -> sink down, swapping with the higher-priority child

    // TODO (P1): void heapify()           -> bottom-up build: for i = size/2 - 1 down to 0: downHeap(i). O(n)

    // ---------------------------------------------------------------------
    // Operations used by APQ
    // ---------------------------------------------------------------------

    // TODO (P1): APQEntry<K,V> insert(K key, V value)  -> resize if full, place at data[size], upHeap. O(log n)

    // TODO (P1): APQEntry<K,V> top()                   -> data[0] or null if empty. O(1)

    // TODO (P1): APQEntry<K,V> removeAt(int i)         -> swap i with last, shrink size, then
    //                                                      upHeap(i) OR downHeap(i) (only one will move it). O(log n)

    // TODO (P1): void keyChanged(int i)                -> called after a key update: upHeap or downHeap. O(log n)

    // TODO (P1): void setMode(Mode m)                  -> change mode then heapify(). O(n)

    // TODO (P1): Mode getMode(), int size(), boolean isEmpty()

    // TODO (P1): APQEntry<K,V> get(int i)              -> raw access for APQ (validation, peekAt, merge)

    // TODO (P2): void appendAll(Heap<K,V> other)       -> used by merge: copy other's entries to the end
    //                                                      (resize once if needed, fix their index fields),
    //                                                      then heapify() once. O(n + m)
}
