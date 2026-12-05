# Part (b) — Tight Big-O time complexities

`n` = number of entries in this APQ, `m` = number of entries in `otherAPQ`.

| Method | Tight bound | Owner |
|---|---|---|
| `toggle()` | TODO (expected Θ(n)) | Person 2 |
| `remove(e)` | TODO (expected O(log n)) | Person 2 |
| `peekAt(k)` | TODO (expected O(k log k)) | Person 2 |
| `merge(otherAPQ)` | TODO (expected O(n + m)) | Person 2 |

## toggle()
TODO: explain why bottom-up heapify is O(n) (sum of node heights), and why it beats re-inserting (O(n log n)).

## remove(e)
TODO: O(1) to locate e (stored index), O(1) swap with last, then one up-heap OR down-heap of at most height = log n.

## peekAt(k)
TODO: helper heap holds at most k+1 candidates; k pops and up to 2k pushes, each O(log k). Main heap untouched.

## merge(otherAPQ)
TODO: copy m entries O(m) (+ at most one resize, amortized), then one bottom-up heapify over n + m entries O(n + m).
