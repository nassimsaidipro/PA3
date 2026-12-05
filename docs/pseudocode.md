# Part (a) — Pseudocode

Pseudocode only (no Java syntax). Assume a parameterized heap stored in an extendable array `A[0..size-1]`, with mode `MIN` or `MAX`, and location-aware entries (each entry knows its index).

Helper used everywhere:

```
Algorithm higherPriority(a, b):
    if mode is MIN
        return a.key < b.key
    return a.key > b.key
```

---

## replaceKey(e, k) — OWNER: Person 1

```
Algorithm replaceKey(e, k):
    Input: entry e of this APQ, new key k
    Output: the old key of e
    if e is null
        raise IllegalArgumentException
    i ← e.index
    if i < 0 or i ≥ size
        raise IllegalArgumentException
    if A[i] is not the same entry as e or k is null
        raise IllegalArgumentException
    oldKey ← e.key
    e.key ← k
    if i > 0 and higherPriority(A[i], A[floor((i - 1) / 2)])
        upHeap(i)
    else
        downHeap(i)
    return oldKey
```

## state() — OWNER: Person 1

```
Algorithm state():
    return the heap's current mode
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
