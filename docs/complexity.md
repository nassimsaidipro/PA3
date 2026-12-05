# Part (b) — Tight Big-O time complexities

`n` = number of entries in this APQ, `m` = number of entries in `otherAPQ`, `k` = the argument of `peekAt`.

| Method            | Tight bound |
| ----------------- | ----------- |
| `toggle()`        | Θ(n)        |
| `remove(e)`       | O(log n)    |
| `peekAt(k)`       | O(k log k)  |
| `merge(otherAPQ)` | Θ(n + m)    |

## toggle()

Toggling flips the mode and rebuilds the heap with bottom-up heapify: `downHeap(i)` for `i = n/2 - 1` down to `0`.
A node at height `h` sinks at most `h` levels, and there are at most `⌈n / 2^(h+1)⌉` nodes of height `h`, so the total work is
`Σ_h (n / 2^(h+1)) · h = n · Σ_h h / 2^(h+1) ≤ n`, which is O(n).
It is also Ω(n), because every internal node is visited once. So toggle is **Θ(n)**.
This beats re-inserting all entries into a new heap, which costs O(n log n).
(A min-heap read backwards is not a max-heap, so the rebuild cannot be skipped.)

## remove(e)

Entries are location-aware: `e` stores its array index, so finding it is O(1) (no O(n) search).
We swap `A[e.index]` with the last element, shrink the size, and then fix the moved element with **either** one up-heap **or** one down-heap.
Each of those walks at most one root-to-leaf path, of length `⌊log₂ n⌋`.
So remove(e) is **O(log n)**, and Θ(log n) in the worst case: removing a leaf whose replacement must climb to the root.

## peekAt(k)

A naive approach copies the heap and calls removeTop `k` times, which is O(n + k log n).
Instead, the `k`-th entry is found without touching the main heap:
a helper heap of candidate positions starts with the root. Each round pops the best candidate and pushes its (at most 2) children.
The `j`-th pop is the `j`-th entry in priority order, because a node only becomes a candidate after its parent has been popped.
Every round removes 1 candidate and adds at most 2, so the helper holds at most `k + 1` entries.
`k` pops and at most `2k` pushes, each O(log k), give **O(k log k)**, independent of `n`. For the worst case `k = n` this is O(n log n).

## merge(otherAPQ)

1. Extend the array at most once to fit `n + m` entries: O(n + m) copy.
2. Append the `m` entries of `otherAPQ` and fix their stored indices: O(m).
3. One bottom-up heapify over `n + m` entries, in this APQ's mode: O(n + m) (same argument as toggle).

Total: **Θ(n + m)**. Inserting the entries one by one into a fresh heap would cost O((n + m) log(n + m)). (If `m` is much smaller than `n`, inserting just the `m` entries, O(m log(n + m)), would be cheaper. We use one rebuild because it is always linear and its cost does not depend on the order of the input.)
