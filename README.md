# PA3 — The Advanced PQ (APQ)

A priority queue that switches between min-heap and max-heap mode, built on one parameterized heap stored in a self-resizing array.

**Authors**
- TODO: Full official name — Student ID
- TODO: Full official name — Student ID

## Layout
| File | What |
|---|---|
| `src/Mode.java` | `MIN` / `MAX` |
| `src/APQEntry.java` | location-aware key/value entry |
| `src/Heap.java` | one heap for both modes, dynamic array |
| `src/APQ.java` | the ADT (12 methods) |
| `src/APQDemo.java` | 20+ examples |
| `docs/pseudocode.md` | deliverable (a) |
| `docs/complexity.md` | deliverable (b) |
| `TASKS.md` | who does what |

## Run
```
javac -d out src/*.java
java -cp out APQDemo
```
