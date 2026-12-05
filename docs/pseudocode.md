# Part (a) — Pseudocode

Pseudocode only (no Java syntax). Assume a parameterized heap stored in an extendable array `A[0..size-1]`, with mode `MIN` or `MAX`, and location-aware entries (each entry knows its index).

Helper used everywhere:

```
Algorithm higherPriority(a, b):
    TODO
```

---

## replaceKey(e, k) — OWNER: Person 1

```
Algorithm replaceKey(e, k):
    Input: entry e of this APQ, new key k
    Output: the old key of e
    TODO
```

## state() — OWNER: Person 1

```
Algorithm state():
    TODO
```

## peekAt(n) — OWNER: Person 2

```
Algorithm peekAt(n):
    Input: integer n, 1 <= n <= size
    Output: the n-th entry in priority order (heap unchanged)
    TODO
```

## merge(otherAPQ) — OWNER: Person 2

```
Algorithm merge(otherAPQ):
    Input: another APQ
    Output: this APQ contains all entries, mode unchanged
    TODO
```
