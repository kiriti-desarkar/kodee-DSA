# R1 Optimal: three pointers, one pass (Dutch National Flag)
```
low = 0          # next spot for a 0 (front wall)
mid = 0          # the reader
high = last      # next spot for a 2 (back wall)
until the unchecked zone is empty (mid <= high):
    a 0: swap it to low, low up, mid up
    a 1: already in the middle, mid up
    a 2: swap it to high, high down, mid STAYS
```
Four zones at every moment: `[0 .. low)` zeros · `[low .. mid)` ones · `[mid .. high]` unchecked · `(high .. end]` twos.

Derivation: Move Zeros split two kinds of value with one wall and two pointers, in one pass. Sort Colors has three kinds, so two walls: zeros pile up at the front wall (`low`), twos at the back wall (`high`), and the ones are left in the middle by themselves. `mid` reads the unchecked zone.

Why mid stays after a swap with high: the card that comes back from `high` is still unchecked, so `mid` must read it. Why mid moves after a swap with low: the card that comes back from `low` is already checked (it is a 1), so `mid` can step on.

Dry run on example 1, `[2, 0, 2, 1, 1, 0]`:
| mid reads | action | nums after | low mid high |
|---|---|---|---|
| 2 | swap with high (a 0), high down, mid stays | `[0, 0, 2, 1, 1, 2]` | 0 0 4 |
| 0 | swap with low (itself), both up | same | 1 1 4 |
| 0 | swap with low (itself), both up | same | 2 2 4 |
| 2 | swap with high (a 1), high down, mid stays | `[0, 0, 1, 1, 2, 2]` | 2 2 3 |
| 1 | mid up | same | 2 3 3 |
| 1 | mid up, mid passes high: stop | same | 2 4 3 |

Example 2, `[2, 0, 1]`: the 2 swaps with the 1 (`[1, 0, 2]`), the 1 steps on, the 0 swaps with low (`[0, 1, 2]`), mid passes high.

Chant: **Zeros to low, twos to high, ones stay put, mid moves by.**

Complexity: O(n) time, one pass (each step either moves `mid` up or `high` down). O(1) extra space.
