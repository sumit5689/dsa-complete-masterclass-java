# Singly Linked List

## English

A singly linked list stores each value in a node. Every node points to the next node; the list keeps `head`, `tail`, and `size`. Inserting or removing at either end is O(1), while reaching an arbitrary index is O(n). `removeValue` removes the first match and `reverse` rewires links in place.

### Dry run

`addLast(10)`, `addLast(20)`, `addFirst(5)` creates `head → 5 → 10 → 20 ← tail`. `insert(2, 15)` changes the link after 10: `5 → 10 → 15 → 20`. Reversing produces `20 → 15 → 10 → 5`.

## हिंदी

Singly linked list में हर node value और अगले node का reference रखता है। List में `head`, `tail` और `size` रखे जाते हैं। शुरुआत या अंत में insertion/removal O(1) है; किसी index तक पहुँचने में O(n) समय लगता है। `removeValue` पहली matching value हटाता है और `reverse` links को in-place उलटता है।

## Complexity

| Operation | Time | Extra space |
|---|---:|---:|
| `addFirst`, `removeFirst` | O(1) | O(1) |
| `addLast` | O(1) | O(1) |
| `removeLast`, `get`, `set`, `insert` | O(n) | O(1) |
| `contains`, `removeValue`, `toArray`, `reverse` | O(n) | O(1), except returned array |

Invalid indices throw `IndexOutOfBoundsException`; removing from an empty list throws `IllegalStateException`.
