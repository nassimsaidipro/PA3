# PA3 — Advanced PQ: task split

Work is **sequential**: Person 1 builds the heap and the core APQ, then Person 2 builds on it.
Every `TODO (P1)` / `TODO (P2)` in the code marks who does what.

Hard rule for both: **no ArrayList, LinkedList, Vector, PriorityQueue, TreeMap, Collections, or any library list/tree/heap.** Only plain arrays we resize ourselves. Breaking this voids the assignment.

Build & run:
```
javac -d out src/*.java
java -cp out APQDemo
```

---

## Person 1 — Heap + core APQ (do first)

### Code
- [ ] `APQEntry.java` — constructor, getters, package-private setters (key, value, index), `toString()`
- [ ] `Heap.java`
  - [ ] constructor (`DEFAULT_CAPACITY = 4`)
  - [ ] `higherPriority(a, b)` — the only place MIN vs MAX differs
  - [ ] `resize(newCapacity)` — doubles the array, prints `[resize] old -> new`
  - [ ] `swap(i, j)` — must also update both entries' `index`
  - [ ] `upHeap(i)`, `downHeap(i)`
  - [ ] `heapify()` — bottom-up, O(n)
  - [ ] `insert`, `top`, `removeAt(i)`, `keyChanged(i)`, `setMode`, `getMode`, `size`, `isEmpty`, `get(i)`
- [ ] `APQ.java` — methods 1–10:
  `toggle`, `removeTop`, `insert`, `top`, `remove(e)`, `replaceKey`, `replaceValue`, `state`, `isEmpty`, `size`, and `validate(e)`
- [ ] Quick sanity check in a scratch `main` (insert, removeTop until empty → keys come out sorted, in both modes)

### Written
- [ ] `docs/pseudocode.md` — `higherPriority`, `replaceKey(e, k)`, `state()`

### Handoff
- [ ] Push, then tell Person 2 the core is done and anything tricky (e.g. how `removeAt` decides up vs down)

---

## Person 2 — Advanced methods, demo, report, submission (after Person 1)

### Code
- [ ] `Heap.appendAll(other)` — copy entries, fix their `index`, resize once if needed, `heapify()` once
- [ ] `APQ.peekAt(n)` — helper heap of candidates, main heap not modified, `IndexOutOfBoundsException` when out of range
- [ ] `APQ.merge(otherAPQ)` — keeps this APQ's mode, empties `otherAPQ`, rejects merging with itself
- [ ] `APQ.toString()` — mode + array contents
- [ ] `APQDemo.java` — implement all 26 examples (≥ 20 required). Must show:
  - every ADT operation
  - several array extensions (resize lines visible)
  - many up-heap and down-heap cases
  - changing keys (up and down), removing from root / middle / leaf
  - error cases (out of bounds, invalid entry, merge with self)

### Written
- [ ] `docs/pseudocode.md` — `peekAt(n)`, `merge(otherAPQ)`
- [ ] `docs/complexity.md` — tight Big-O + explanation for `toggle`, `remove(e)`, `peekAt(n)`, `merge`
- [ ] Export both docs (and the demo output) into the final report (PDF/Word)

### Submission
- [ ] Put official full names + student IDs in `README.md`, the report, and the top comment of every `.java` file
- [ ] ZIP named `ID1_LASTNAME1_ID2_LASTNAME2.zip` (last names capitalized) containing: `src/`, report, demo output
- [ ] Final check: `javac` compiles with zero errors, demo runs end to end with no exceptions escaping

---

## Shared conventions
- Keys: `K extends Comparable<K>`. Null keys → `IllegalArgumentException`.
- `peekAt` is 1-based: `peekAt(1) == top()`.
- `removeTop()` / `top()` on empty → return `null`.
- Entry from another APQ or already removed → `IllegalArgumentException`.
