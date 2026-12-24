# 34. Hashing Techniques

Package: `m34_hashing_techniques` · 7 lectures · 2 done

Put this line at the top of every file in this folder:

```java
package m34_hashing_techniques;
```

## Introduction and Basics of Hashing

- [x] Introduction to Hashing Technique
- [x] Hashing Technique
- [ ] Hash Functions

## Collision Resolution Methods

- [ ] Chaining
- [ ] Linear Probing
- [ ] Quadratic Probing

## Advanced Hashing Concepts

- [ ] Map Or Dictionaries

## Code in this folder

| File | What it has |
|------|-------------|
| `DirectAddressTable.java` | Lectures 1 and 2, code complete. Ideal hashing, h(key) = key, on a `boolean[]`: `insert`, `contains`, `delete`, `checkKey` (0 is a valid key, `key >= present.length` is not). Tested: keys -1, 0, 20, 21, 22 with `maxKey` 20, `maxKey` 0, duplicate insert, delete twice |
| `HashFunctions.java` | Lecture 3. `modulo`, `midSquare`, `folding` |
| `HashTable.java` | Lectures 4 to 6. Interface for the three tables of int keys: `insert`, `contains`, `delete`, `size`, `capacity`, `loadFactor`, `display` |
| `Node.java` | Lecture 4. Node of a chain |
| `ChainingHashTable.java` | Lecture 4. Array of sorted linked lists |
| `LinearProbingHashTable.java` | Lecture 5. Next free slot, delete rehashes the keys after the hole |
| `QuadraticProbingHashTable.java` | Lecture 6. Step i * i, delete marks the slot as deleted |
| `Entry.java` | Lecture 7. Key-value pair in a chain |
| `ChainedHashMap.java` | Lecture 7. Generic map with chaining, doubles its capacity when the loading factor goes over 0.75 |
| `HashFunctionsDemo.java` | `main()` for lectures 1 to 3. Expected output is in the comments above each method, in all four demos |
| `ChainingDemo.java` | `main()` for lecture 4 |
| `ProbingDemo.java` | `main()` for lectures 5 and 6 |
| `HashMapDemo.java` | `main()` for lecture 7 |

[Back to all modules](../../README.md)
