/**
 * Demo / test driver: at least 20 representative examples (deliverable c).
 *
 * Every example prints a header, what it does, and the APQ before/after.
 * Run:  javac -d out src/*.java  &&  java -cp out APQDemo
 *
 * OWNER: Person 2 (needs Person 1's work done first)
 */
public class APQDemo {

    public static void main(String[] args) {
        example01_insertIntoEmptyMin();
        example02_insertTriggersResize();
        example03_multipleResizes();
        example04_topMin();
        example05_removeTopMinUntilEmpty();
        example06_toggleMinToMax();
        example07_toggleMaxToMin();
        example08_removeTopMax();
        example09_removeLeaf();
        example10_removeMiddleUpHeap();
        example11_removeMiddleDownHeap();
        example12_removeRoot();
        example13_replaceKeyDecreaseUpHeap();
        example14_replaceKeyIncreaseDownHeap();
        example15_replaceKeyInMaxMode();
        example16_replaceValue();
        example17_stateIsEmptySize();
        example18_peekAtMin();
        example19_peekAtMax();
        example20_peekAtOutOfBounds();
        example21_mergeSameMode();
        example22_mergeDifferentModes();
        example23_mergeWithEmpty();
        example24_invalidEntryRejected();
        example25_duplicateKeys();
        example26_heapSortWithRemoveTop();
    }

    // TODO (P2): helper  static void header(String title)  -> prints "===== title ====="

    // TODO (P2): implement each example. Suggested content:
    static void example01_insertIntoEmptyMin()        { /* insert 5 keys into an empty MIN APQ, print after each */ }
    static void example02_insertTriggersResize()      { /* insert 5 into capacity 4 -> show "[resize] 4 -> 8" */ }
    static void example03_multipleResizes()           { /* insert 40 keys -> 4->8->16->32->64 */ }
    static void example04_topMin()                    { /* top() returns smallest, size unchanged */ }
    static void example05_removeTopMinUntilEmpty()    { /* removeTop until empty, keys come out sorted; removeTop on empty -> null */ }
    static void example06_toggleMinToMax()            { /* toggle, top() is now the largest */ }
    static void example07_toggleMaxToMin()            { /* toggle twice returns to MIN, heap still valid */ }
    static void example08_removeTopMax()              { /* removeTop in MAX mode, keys come out descending */ }
    static void example09_removeLeaf()                { /* remove(e) where e is the last array slot */ }
    static void example10_removeMiddleUpHeap()        { /* remove(e) where the replacement must go UP */ }
    static void example11_removeMiddleDownHeap()      { /* remove(e) where the replacement must go DOWN */ }
    static void example12_removeRoot()                { /* remove(top()) behaves like removeTop */ }
    static void example13_replaceKeyDecreaseUpHeap()  { /* MIN: lower a leaf's key -> it bubbles to the root */ }
    static void example14_replaceKeyIncreaseDownHeap(){ /* MIN: raise the root's key -> it sinks */ }
    static void example15_replaceKeyInMaxMode()       { /* same as above in MAX mode, returns old key */ }
    static void example16_replaceValue()              { /* value changes, order unchanged, returns old value */ }
    static void example17_stateIsEmptySize()          { /* state(), isEmpty(), size() through inserts/removes/toggle */ }
    static void example18_peekAtMin()                 { /* peekAt(1..size) in MIN = sorted ascending, heap unchanged */ }
    static void example19_peekAtMax()                 { /* peekAt(1..size) in MAX = sorted descending */ }
    static void example20_peekAtOutOfBounds()         { /* peekAt(0), peekAt(size+1) -> catch and print exception */ }
    static void example21_mergeSameMode()             { /* MIN + MIN, result valid, other is empty */ }
    static void example22_mergeDifferentModes()       { /* MAX + MIN -> result stays MAX */ }
    static void example23_mergeWithEmpty()            { /* merge with empty APQ and into empty APQ; merge with self -> exception */ }
    static void example24_invalidEntryRejected()      { /* remove an already removed entry / entry from another APQ -> exception */ }
    static void example25_duplicateKeys()             { /* several equal keys, all come out */ }
    static void example26_heapSortWithRemoveTop()     { /* random keys, removeTop all -> sorted; check with a loop, print PASS/FAIL */ }
}
