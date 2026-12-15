# Dynamic Array (Resizable Array)

## English

`DynamicArray` stores integers in a normal `int[]`, while presenting a flexible size. It starts with capacity 2. When full, it allocates a new array with double capacity and copies the elements. When the array becomes at most 25% full, it halves capacity, but never below 2. `clear()` resets storage to the minimum capacity.

### Dry run

Starting with `capacity = 2`:

1. `add(10)`, `add(20)` → `[10, 20]`, capacity 2.
2. `add(30)` → grow to capacity 4, then `[10, 20, 30]`.
3. `insert(1, 15)` → shift `20, 30` right → `[10, 15, 20, 30]`.
4. `removeAt(1)` → shift left → `[10, 20, 30]`.

`insert` accepts indices from `0` through `size`; element access and removal require `0` through `size - 1`.

## हिंदी

`DynamicArray` अंदर से साधारण `int[]` इस्तेमाल करता है, लेकिन उसका logical size बदल सकता है। शुरुआत में capacity 2 होती है। array भरने पर capacity double होती है और elements copy होते हैं। जब array 25% या उससे कम भर जाए, capacity आधी की जाती है, लेकिन 2 से कम नहीं होती। `clear()` array को फिर minimum capacity पर ले आता है।

### Dry run

`capacity = 2` से शुरू करें: दो values के बाद तीसरी value जोड़ने पर capacity 4 हो जाती है। `insert(1, 15)` index 1 के बाद वाले elements को right shift करता है। `removeAt(1)` elements को left shift करके gap भरता है।

## Complexity

| Operation | Time | Extra space |
|---|---:|---:|
| `get`, `set`, `contains` (worst case), `isEmpty`, `size`, `capacity` | O(1), O(n), O(1) | O(1) |
| `add` | O(1) amortized, O(n) on growth | O(n) on growth |
| `insert`, `removeAt`, `removeValue` | O(n) | O(1), excluding resize |
| `toArray`, `clear` | O(n) | O(n) for returned copy |

## Edge cases

- Empty removal and invalid indices throw `IndexOutOfBoundsException`.
- Removing a missing value returns `false`.
- `removeValue` removes only the first matching value.
- `toArray` returns a copy, so callers cannot mutate internal storage.
