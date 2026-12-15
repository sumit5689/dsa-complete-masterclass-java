# Remaining Data Structures

## English + हिंदी

This topic completes the core collection structures: a doubly linked list (`prev` and `next` links), a circular linked list (tail points to head), a LIFO stack, a FIFO queue, a key/value hash table, and a binary search tree (BST).

Dry run: inserting `1, 2, 3` into a circular list creates `tail → 1 → 2 → 3 → 1`. A stack pushed with `1, 2` pops `2`; a queue offered `1, 2` polls `1`. In a BST, inserting `4, 2, 6, 1, 3` gives sorted in-order output `[1, 2, 3, 4, 6]` (with 5 omitted).

हिंदी में: doubly list में दोनों दिशाओं के links होते हैं। Circular list में आखिरी node फिर head को point करता है। Stack में last-in-first-out और queue में first-in-first-out नियम होता है। Hash table key से value खोजती है और BST में छोटे values left तथा बड़े values right में जाते हैं।

| Structure | Main operations | Typical time |
|---|---|---:|
| Doubly linked list | end add/remove | O(1) |
| Circular linked list | end add, first remove | O(1) |
| Stack / Queue | push-pop / offer-poll | O(1) |
| Hash table | put/get | O(1) average |
| BST | insert/search | O(log n) average, O(n) worst |

Empty stack/queue operations throw `NoSuchElementException`; empty linked-list removals throw `IllegalStateException`.
