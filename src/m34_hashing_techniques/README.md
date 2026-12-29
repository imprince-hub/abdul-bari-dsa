# 34. Hashing Techniques

Package: `m34_hashing_techniques` · 7 lectures · 7 done

Put this line at the top of every file in this folder:

```java
package m34_hashing_techniques;
```

## Introduction and Basics of Hashing

- [x] Introduction to Hashing Technique
- [x] Hashing Technique
- [x] Hash Functions

## Collision Resolution Methods

- [x] Chaining
- [x] Linear Probing
- [x] Quadratic Probing

## Advanced Hashing Concepts

- [x] Map Or Dictionaries

## Code in this folder

| File | What it has |
|------|-------------|
| `DirectAddressTable.java` | Lectures 1 and 2, code complete. Ideal hashing, h(key) = key, on a `boolean[]`: `insert`, `contains`, `delete`, `checkKey` (0 is a valid key, `key >= present.length` is not). Tested: keys -1, 0, 20, 21, 22 with `maxKey` 20, `maxKey` 0, duplicate insert, delete twice |
| `HashFunctions.java` | Lecture 3, code complete. `modulo` (adds `size` only when the remainder is negative, so -10 mod 10 is 0), `midSquare` (middle digit, or middle two when the square has an even number of digits), `folding` (two-digit parts from the right). All three end with mod `size`, and cast to `long` before squaring or `Math.abs`. Tested against separate reference versions: `modulo` on 50050 pairs, `midSquare` on keys -5000 to 5000, `folding` on keys -20000 to 20000 and 50000 random keys, `Integer.MIN_VALUE`, size 0 and -1 (0 failures) |
| `HashTable.java` | Lectures 4 to 6. Interface for the three tables of int keys: `insert`, `contains`, `delete`, `size`, `capacity`, `loadFactor`, `display` |
| `Node.java` | Lecture 4. Node of a chain |
| `ChainingHashTable.java` | Lecture 4, code complete. Array of sorted linked lists. `insert`, `contains` and `delete` share one loop (stop at the first key that is not smaller); `insert` and `delete` change `table[index]` when `previous` is null, else `previous.next`. Tested: every expected output in `ChainingDemo`, delete of head, middle, last and missing key, empty table, capacity 1, `Integer.MIN_VALUE` and `MAX_VALUE`, 1000 random insert/delete rounds against a `HashSet` (0 failures) |
| `LinearProbingHashTable.java` | Lecture 5, code complete. Next free slot, `(home + i) % capacity`, empty slot is `null`. `indexOf` (null check before `==`, because `Integer` is unboxed), `insert`, `contains`, `delete` (empties the slot, then takes out and inserts again every key up to the next empty slot). Tested: expected output of the lecture 5 part of `ProbingDemo`, delete of each key of the 9-key table, wrap around the end, full table, capacity 1, `Integer.MIN_VALUE` and `MAX_VALUE`, 1000 random insert/delete rounds against a `HashSet` (0 failures) |
| `QuadraticProbingHashTable.java` | Lecture 6, code complete. `probe` is `(home + i * i) % capacity`, computed in `long` and cast to `int` after the mod. `indexOf` stops at a never used slot and goes past a deleted one, `insert` checks for a duplicate first and may reuse a deleted slot, `delete` sets the slot to `null` and marks it deleted. Tested: every expected output in `ProbingDemo`, search past a deleted slot, no free slot in a table that is not full, capacity 1, `probe` with `i` up to 2000000000, 1000 random rounds against a slot by slot model (0 failures) |
| `Entry.java` | Lecture 7. Key-value pair in a chain |
| `ChainedHashMap.java` | Lecture 7, code complete. Generic map with chaining, doubles its capacity when the loading factor goes over 0.75. `findEntry` (used by `get`, `getOrDefault`, `containsKey`, `put`) compares with `equals`, `put` adds a new entry at the head of its chain, `rehash` saves `next` first and then moves the same entries to their index in the new table, `remove` unlinks and returns the value. Missing key throws `NoSuchElementException`, null key or value `NullPointerException`. Tested: every expected output in `HashMapDemo`, `"Aa"` and `"BB"` (same hashCode), 200000 String keys, 1000 random put/remove rounds against `java.util.HashMap` (0 failures) |
| `HashFunctionsDemo.java` | `main()` for lectures 1 to 3. Expected output is in the comments above each method, in all four demos |
| `ChainingDemo.java` | `main()` for lecture 4 |
| `ProbingDemo.java` | `main()` for lectures 5 and 6 |
| `HashMapDemo.java` | `main()` for lecture 7 |

[Back to all modules](../../README.md)
