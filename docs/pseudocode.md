# Part (a) — Pseudocode

Pseudocode only (no Java syntax). Assume a parameterized heap stored in an extendable array `A[0..size-1]`, with mode `MIN` or `MAX`, and location-aware entries (each entry knows its index).

Helper used everywhere:

```
Algorithm higherPriority(a, b):
    if mode is MIN
        return a.key < b.key
    return a.key > b.key

Algorithm upHeap(i):
    while i > 0 and higherPriority(A[i], A[floor((i - 1) / 2)])
        p ← floor((i - 1) / 2)
        swap A[i] and A[p], and update both entries' index
        i ← p

Algorithm downHeap(i):
    while 2i + 1 < size
        c ← 2i + 1
        if c + 1 < size and higherPriority(A[c + 1], A[c])
            c ← c + 1
        if not higherPriority(A[c], A[i])
            return
        swap A[i] and A[c], and update both entries' index
        i ← c
```

---

## replaceKey(e, k)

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

## state()

```
Algorithm state():
    return the heap's current mode
```

## peekAt(n)

```
Algorithm peekAt(n):
    Input: integer n, 1 ≤ n ≤ size
    Output: the n-th entry in priority order (heap unchanged)
    if n < 1 or n > size
        raise IndexOutOfBoundsException
    C ← new empty heap in the same mode, capacity n + 1
            { each candidate is (key of A[i], position i) }
    C.insert(A[0].key, 0)
    loop
        (key, i) ← C.removeTop()
        n ← n - 1
        if n = 0
            return A[i]
        for c in { 2i + 1, 2i + 2 }
            if c < size
                C.insert(A[c].key, c)
```

## merge(otherAPQ)

```
Algorithm merge(otherAPQ):
    Input: another APQ
    Output: this APQ contains all entries, mode unchanged
    if otherAPQ is null or otherAPQ is this APQ
        raise IllegalArgumentException
    B ← otherAPQ's array, m ← otherAPQ.size
    if size + m > capacity of A
        newCapacity ← capacity of A
        while newCapacity < size + m
            newCapacity ← 2 · newCapacity
        copy A into a new array of length newCapacity
    for j ← 0 to m - 1
        A[size] ← B[j]
        A[size].index ← size
        size ← size + 1
        B[j] ← null
    otherAPQ.size ← 0
    { bottom-up heapify with this APQ's mode }
    for i ← floor(size / 2) - 1 down to 0
        downHeap(i)
```
