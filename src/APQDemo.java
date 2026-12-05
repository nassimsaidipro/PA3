import java.util.Random;

/**
 * Demo / test driver for the APQ ADT: 26 representative examples (deliverable c).
 *
 * Each example prints a header, the APQ (mode + raw heap array) before and after
 * the operation, and [PASS]/[FAIL] lines that check the result. "[resize] a -> b"
 * lines are printed by the heap whenever its array is extended.
 *
 *
 * Authors: Darwinsh Saint-Jean (40341644), Nassim Saidi (40345885)
 */
public class APQDemo {

    private static int passed = 0;
    private static int failed = 0;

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
        example23_mergeWithEmptyAndSelf();
        example24_invalidEntryRejected();
        example25_duplicateKeys();
        example26_heapSortWithRemoveTop();

        System.out.println();
        System.out.println("===== SUMMARY: " + passed + " checks passed, " + failed + " failed =====");
    }

    // ------------------------------------------------------------------ helpers

    private static void header(String title) {
        System.out.println();
        System.out.println("===== " + title + " =====");
    }

    private static void show(String label, APQ<Integer, String> apq) {
        System.out.println("  " + label + ": " + apq + "   size=" + apq.size());
    }

    private static void check(boolean ok, String what) {
        System.out.println("  [" + (ok ? "PASS" : "FAIL") + "] " + what);
        if (ok) {
            passed++;
        } else {
            failed++;
        }
    }

    /** Builds an APQ by inserting the keys in the given order; value of key k is "v" + k. */
    private static APQ<Integer, String> build(Mode mode, int... keys) {
        APQ<Integer, String> apq = new APQ<>(mode);
        for (int k : keys) {
            apq.insert(k, "v" + k);
        }
        return apq;
    }

    /** Keys in priority order, read with peekAt (does not modify the APQ). */
    private static String order(APQ<Integer, String> apq) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= apq.size(); i++) {
            sb.append(i == 1 ? "" : " ").append(apq.peekAt(i).getKey());
        }
        return sb.toString();
    }

    /** Removes everything with removeTop and returns the keys in the order they came out. */
    private static String drain(APQ<Integer, String> apq) {
        StringBuilder sb = new StringBuilder();
        while (!apq.isEmpty()) {
            sb.append(sb.length() == 0 ? "" : " ").append(apq.removeTop().getKey());
        }
        return sb.toString();
    }

    // ------------------------------------------------------------------ examples

    static void example01_insertIntoEmptyMin() {
        header("01 insert into an empty MIN APQ (up-heap on every insert)");
        APQ<Integer, String> apq = new APQ<>(Mode.MIN);
        for (int k : new int[] {7, 3, 9, 1}) {
            apq.insert(k, "v" + k);
            show("after insert(" + k + ")", apq);
        }
        check(apq.top().getKey() == 1, "top() is the smallest key 1");
        check(apq.size() == 4, "size() is 4");
    }

    static void example02_insertTriggersResize() {
        header("02 5th insert into capacity 4 extends the array");
        APQ<Integer, String> apq = build(Mode.MIN, 10, 20, 30, 40);
        show("before", apq);
        apq.insert(5, "v5");
        show("after insert(5)", apq);
        check(apq.size() == 5 && apq.top().getKey() == 5, "all 5 entries kept, 5 bubbled to the root");
    }

    static void example03_multipleResizes() {
        header("03 40 inserts: array extended 4 -> 8 -> 16 -> 32 -> 64");
        APQ<Integer, String> apq = new APQ<>(Mode.MIN);
        for (int k = 40; k >= 1; k--) {
            apq.insert(k, "v" + k);
        }
        check(apq.size() == 40, "size() is 40");
        check(apq.top().getKey() == 1, "top() is 1 after inserting in descending order");
    }

    static void example04_topMin() {
        header("04 top() returns the minimum without removing it");
        APQ<Integer, String> apq = build(Mode.MIN, 8, 4, 6, 2);
        show("apq", apq);
        APQEntry<Integer, String> top = apq.top();
        System.out.println("  top() = " + top);
        check(top.getKey() == 2 && apq.size() == 4, "top() is (2, v2) and size is still 4");
        check(new APQ<Integer, String>().top() == null, "top() on an empty APQ returns null");
    }

    static void example05_removeTopMinUntilEmpty() {
        header("05 removeTop() in MIN mode until empty (down-heap each time)");
        APQ<Integer, String> apq = build(Mode.MIN, 5, 9, 1, 7, 3, 8, 2);
        show("before", apq);
        String out = drain(apq);
        System.out.println("  removed in order: " + out);
        check(out.equals("1 2 3 5 7 8 9"), "keys come out ascending");
        check(apq.removeTop() == null, "removeTop() on an empty APQ returns null");
    }

    static void example06_toggleMinToMax() {
        header("06 toggle() MIN -> MAX rebuilds the heap; old entry handles still work");
        APQ<Integer, String> apq = build(Mode.MIN, 1, 2, 3, 4, 5, 6, 7);
        APQEntry<Integer, String> e3 = apq.peekAt(3);
        show("before", apq);
        apq.toggle();
        show("after toggle()", apq);
        check(apq.state() == Mode.MAX && apq.top().getKey() == 7, "state is MAX and top() is 7");
        apq.remove(e3);
        check(order(apq).equals("7 6 5 4 2 1"), "entry 3 (taken before toggle) removed correctly");
    }

    static void example07_toggleMaxToMin() {
        header("07 toggle() twice returns to MIN with a valid heap");
        APQ<Integer, String> apq = build(Mode.MIN, 4, 8, 1, 6, 3);
        apq.toggle();
        show("after 1st toggle()", apq);
        apq.toggle();
        show("after 2nd toggle()", apq);
        check(apq.state() == Mode.MIN, "state is MIN again");
        check(order(apq).equals("1 3 4 6 8"), "priority order is ascending");
    }

    static void example08_removeTopMax() {
        header("08 removeTop() in MAX mode");
        APQ<Integer, String> apq = build(Mode.MAX, 5, 9, 1, 7, 3);
        show("before", apq);
        String out = drain(apq);
        System.out.println("  removed in order: " + out);
        check(out.equals("9 7 5 3 1"), "keys come out descending");
    }

    static void example09_removeLeaf() {
        header("09 remove(e) where e is the last array slot (no heap repair needed)");
        APQ<Integer, String> apq = new APQ<>(Mode.MIN);
        for (int k = 1; k <= 4; k++) {
            apq.insert(k, "v" + k);
        }
        APQEntry<Integer, String> last = apq.insert(5, "v5");
        show("before", apq);
        APQEntry<Integer, String> removed = apq.remove(last);
        show("after remove(" + removed + ")", apq);
        check(removed == last && order(apq).equals("1 2 3 4"), "leaf removed, rest unchanged");
    }

    static void example10_removeMiddleUpHeap() {
        header("10 remove(e) from the middle: replacement must go UP");
        // array [1, 10, 2, 11, 12, 3, 4]; removing 11 moves 4 under 10, so 4 bubbles up
        APQ<Integer, String> apq = new APQ<>(Mode.MIN);
        APQEntry<Integer, String> e11 = null;
        for (int k : new int[] {1, 10, 2, 11, 12, 3, 4}) {
            APQEntry<Integer, String> e = apq.insert(k, "v" + k);
            if (k == 11) {
                e11 = e;
            }
        }
        show("before", apq);
        apq.remove(e11);
        show("after remove(11)", apq);
        check(apq.toString().equals("MIN [(1, v1), (4, v4), (2, v2), (10, v10), (12, v12), (3, v3)]"),
                "4 moved up above 10");
    }

    static void example11_removeMiddleDownHeap() {
        header("11 remove(e) from the middle: replacement must go DOWN");
        // array [1..7]; removing 2 puts 7 at index 1, which sinks below 4
        APQ<Integer, String> apq = new APQ<>(Mode.MIN);
        APQEntry<Integer, String> e2 = null;
        for (int k = 1; k <= 7; k++) {
            APQEntry<Integer, String> e = apq.insert(k, "v" + k);
            if (k == 2) {
                e2 = e;
            }
        }
        show("before", apq);
        apq.remove(e2);
        show("after remove(2)", apq);
        check(apq.toString().equals("MIN [(1, v1), (4, v4), (3, v3), (7, v7), (5, v5), (6, v6)]"),
                "7 moved down below 4");
    }

    static void example12_removeRoot() {
        header("12 remove(top()) behaves like removeTop()");
        APQ<Integer, String> apq = build(Mode.MIN, 3, 1, 4, 1, 5, 9, 2, 6);
        show("before", apq);
        APQEntry<Integer, String> removed = apq.remove(apq.top());
        show("after remove(" + removed + ")", apq);
        check(removed.getKey() == 1 && order(apq).equals("1 2 3 4 5 6 9"), "one 1 removed, heap still valid");
    }

    static void example13_replaceKeyDecreaseUpHeap() {
        header("13 replaceKey(): lowering a leaf's key in MIN mode (up-heap)");
        APQ<Integer, String> apq = new APQ<>(Mode.MIN);
        APQEntry<Integer, String> e7 = null;
        for (int k = 1; k <= 7; k++) {
            e7 = apq.insert(k, "v" + k);
        }
        show("before", apq);
        Integer old = apq.replaceKey(e7, 0);
        show("after replaceKey(7 -> 0)", apq);
        check(old == 7, "returns the old key 7");
        check(apq.top() == e7, "the changed entry is now at the root");
    }

    static void example14_replaceKeyIncreaseDownHeap() {
        header("14 replaceKey(): raising the root's key in MIN mode (down-heap)");
        APQ<Integer, String> apq = build(Mode.MIN, 1, 2, 3, 4, 5, 6, 7);
        APQEntry<Integer, String> root = apq.top();
        show("before", apq);
        Integer old = apq.replaceKey(root, 10);
        show("after replaceKey(1 -> 10)", apq);
        check(old == 1 && apq.top().getKey() == 2, "returns 1, new top is 2");
        check(order(apq).equals("2 3 4 5 6 7 10"), "10 sank to a valid position");
    }

    static void example15_replaceKeyInMaxMode() {
        header("15 replaceKey() in MAX mode, both directions");
        APQ<Integer, String> apq = new APQ<>(Mode.MAX);
        APQEntry<Integer, String> e1 = null;
        for (int k = 1; k <= 7; k++) {
            APQEntry<Integer, String> e = apq.insert(k, "v" + k);
            if (k == 1) {
                e1 = e;
            }
        }
        show("before", apq);
        Integer old = apq.replaceKey(e1, 100);
        show("after replaceKey(1 -> 100)", apq);
        check(old == 1 && apq.top() == e1, "100 rose to the root");
        apq.replaceKey(e1, 0);
        show("after replaceKey(100 -> 0)", apq);
        check(order(apq).equals("7 6 5 4 3 2 0"), "0 sank to a valid position");
    }

    static void example16_replaceValue() {
        header("16 replaceValue() changes the value only");
        APQ<Integer, String> apq = build(Mode.MIN, 5, 3, 8);
        APQEntry<Integer, String> e = apq.peekAt(2);
        show("before", apq);
        String old = apq.replaceValue(e, "changed");
        show("after replaceValue(" + e.getKey() + ", changed)", apq);
        check(old.equals("v5") && e.getValue().equals("changed"), "returns old value v5, new value stored");
        check(order(apq).equals("3 5 8"), "order unchanged");
    }

    static void example17_stateIsEmptySize() {
        header("17 state(), isEmpty(), size() through a sequence of operations");
        APQ<Integer, String> apq = new APQ<>();
        check(apq.state() == Mode.MIN && apq.isEmpty() && apq.size() == 0, "new APQ: MIN, empty, size 0");
        apq.insert(4, "v4");
        apq.insert(2, "v2");
        check(!apq.isEmpty() && apq.size() == 2, "after 2 inserts: not empty, size 2");
        apq.toggle();
        check(apq.state() == Mode.MAX && apq.size() == 2, "after toggle: MAX, size still 2");
        apq.removeTop();
        apq.removeTop();
        check(apq.isEmpty() && apq.size() == 0, "after 2 removeTop: empty again");
    }

    static void example18_peekAtMin() {
        header("18 peekAt(n) in MIN mode = n-th smallest, heap untouched");
        APQ<Integer, String> apq = build(Mode.MIN, 50, 20, 70, 10, 40, 60, 30);
        String before = apq.toString();
        show("apq", apq);
        String out = order(apq);
        System.out.println("  peekAt(1.." + apq.size() + "): " + out);
        check(out.equals("10 20 30 40 50 60 70"), "ascending order");
        check(apq.toString().equals(before), "heap array is unchanged");
    }

    static void example19_peekAtMax() {
        header("19 peekAt(n) in MAX mode = n-th largest");
        APQ<Integer, String> apq = build(Mode.MAX, 50, 20, 70, 10, 40, 60, 30);
        show("apq", apq);
        System.out.println("  peekAt(3) = " + apq.peekAt(3));
        check(apq.peekAt(3).getKey() == 50, "3rd largest is 50");
        check(order(apq).equals("70 60 50 40 30 20 10"), "descending order");
    }

    static void example20_peekAtOutOfBounds() {
        header("20 peekAt(n) out of bounds throws");
        APQ<Integer, String> apq = build(Mode.MIN, 1, 2, 3);
        for (int n : new int[] {0, 4, -1}) {
            try {
                apq.peekAt(n);
                check(false, "peekAt(" + n + ") should throw");
            } catch (IndexOutOfBoundsException ex) {
                check(true, "peekAt(" + n + ") threw: " + ex.getMessage());
            }
        }
    }

    static void example21_mergeSameMode() {
        header("21 merge() two MIN APQs (array extended, one bottom-up rebuild)");
        APQ<Integer, String> a = build(Mode.MIN, 5, 15, 25);
        APQ<Integer, String> b = build(Mode.MIN, 1, 10, 20, 30, 40);
        APQEntry<Integer, String> e30 = b.peekAt(4);
        show("a", a);
        show("b", b);
        a.merge(b);
        show("a after merge", a);
        check(order(a).equals("1 5 10 15 20 25 30 40"), "all 8 entries, ascending");
        check(b.isEmpty(), "other APQ is now empty");
        a.remove(e30);
        check(a.size() == 7, "an entry that came from b can be removed from a");
    }

    static void example22_mergeDifferentModes() {
        header("22 merge() MAX with a MIN APQ: result stays MAX");
        APQ<Integer, String> a = build(Mode.MAX, 3, 9, 6);
        APQ<Integer, String> b = build(Mode.MIN, 8, 1, 12);
        a.merge(b);
        show("a after merge", a);
        check(a.state() == Mode.MAX, "mode is still MAX");
        check(order(a).equals("12 9 8 6 3 1"), "descending order over all entries");
    }

    static void example23_mergeWithEmptyAndSelf() {
        header("23 merge() with an empty APQ, into an empty APQ, and with itself");
        APQ<Integer, String> a = build(Mode.MIN, 2, 4);
        a.merge(new APQ<>(Mode.MAX));
        check(order(a).equals("2 4"), "merging an empty APQ changes nothing");
        APQ<Integer, String> empty = new APQ<>(Mode.MAX);
        empty.merge(a);
        check(empty.state() == Mode.MAX && order(empty).equals("4 2"), "merging into an empty MAX APQ");
        try {
            empty.merge(empty);
            check(false, "merge with itself should throw");
        } catch (IllegalArgumentException ex) {
            check(true, "merge with itself threw: " + ex.getMessage());
        }
    }

    static void example24_invalidEntryRejected() {
        header("24 invalid entries are rejected");
        APQ<Integer, String> a = build(Mode.MIN, 1, 2, 3);
        APQ<Integer, String> b = build(Mode.MIN, 1, 2, 3);
        APQEntry<Integer, String> removed = a.removeTop();
        tryInvalid(() -> a.remove(removed), "remove() of an already removed entry");
        tryInvalid(() -> a.replaceKey(b.top(), 0), "replaceKey() with an entry from another APQ");
        tryInvalid(() -> a.replaceValue(null, "x"), "replaceValue() with null");
        tryInvalid(() -> a.insert(null, "x"), "insert() with a null key");
        check(order(a).equals("2 3"), "a is unchanged by the rejected calls");
    }

    private static void tryInvalid(Runnable op, String what) {
        try {
            op.run();
            check(false, what + " should throw");
        } catch (IllegalArgumentException ex) {
            check(true, what + " threw: " + ex.getMessage());
        }
    }

    static void example25_duplicateKeys() {
        header("25 duplicate keys are all kept");
        APQ<Integer, String> apq = new APQ<>(Mode.MIN);
        apq.insert(5, "a");
        apq.insert(5, "b");
        apq.insert(3, "c");
        apq.insert(5, "d");
        apq.insert(3, "e");
        show("apq", apq);
        String out = drain(apq);
        check(out.equals("3 3 5 5 5"), "removeTop gives 3 3 5 5 5");
    }

    static void example26_heapSortWithRemoveTop() {
        header("26 stress: 200 random keys, mixed operations, sorted output in both modes");
        Random rnd = new Random(42);
        int[] keys = new int[200];
        APQ<Integer, String> apq = new APQ<>(Mode.MIN);
        for (int i = 0; i < keys.length; i++) {
            keys[i] = rnd.nextInt(1000);
            apq.insert(keys[i], "v" + keys[i]);
        }
        for (int i = 0; i < 50; i++) {
            apq.replaceKey(apq.peekAt(1 + rnd.nextInt(apq.size())), rnd.nextInt(1000));
            apq.remove(apq.peekAt(1 + rnd.nextInt(apq.size())));
        }
        check(isSorted(apq, true), "MIN: 150 entries come out ascending");

        apq = new APQ<>(Mode.MIN);
        for (int k : keys) {
            apq.insert(k, "v" + k);
        }
        apq.toggle();
        check(isSorted(apq, false), "after toggle, MAX: 200 entries come out descending");
    }

    private static boolean isSorted(APQ<Integer, String> apq, boolean ascending) {
        int count = apq.size();
        int prev = apq.removeTop().getKey();
        for (int i = 1; i < count; i++) {
            int next = apq.removeTop().getKey();
            if (ascending ? next < prev : next > prev) {
                return false;
            }
            prev = next;
        }
        return apq.isEmpty();
    }
}
