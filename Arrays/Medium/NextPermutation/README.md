# Next Permutation, online-test style

Video: "Next Permutation" on LearnWithKiriti (Kodee and Mr. Tock). Arrays series, episode 21. LeetCode 31, Medium.
Taught as an **online coding test**: Round 1 is five minutes from a blank mind to the optimal (derived from the list of every arrangement, not memorised), then a follow-up on repeated numbers and two extra-time rounds for the better and brute ideas, typed in the SAME method.

Change `nums` in place into the next bigger arrangement of its numbers; if it is already the biggest, wrap to the smallest.
```
[1, 2, 3]  ->  [1, 3, 2]
[3, 2, 1]  ->  [1, 2, 3]      (biggest, so wrap around)
[1, 1, 5]  ->  [1, 5, 1]      (repeats are allowed)
```

| Folder | Approach | Time | Extra space |
|---|---|---|---|
| `Brute-EveryArrangement/` | `buildRows` makes every arrangement, sort the rows, take the first row bigger than `nums` (else `rows[0]`) | O(n! · n) | O(n! · n) |
| `Better-DipSwapSort/` | Find the dip (`pivot`), swap it with the first bigger number from the right (`swapWith`), sort the tail | O(n log n) | O(1) |
| `Optimal-DipSwapReverse/` | Same dip and swap; the tail is still falling, so reverse it (`left`, `right`) | O(n) | O(1) |

## Rebuild it
**Find the dip. Swap it a little bigger. Reverse the tail.**
- Write the rows in dictionary order: the next row changes as little as possible, as far right as possible.
- From the right, a falling tail is already its biggest arrangement: nothing to gain there. The first number smaller than its right neighbour (the dip, `pivot`) is the one that must grow.
- It grows by the smallest step: swap it with the first number bigger than it, from the right.
- The tail was falling and still is after the swap. Smallest first = reversed: reverse it (sorting works too, that's the better one).
- No dip at all (3 2 1): it's the biggest row, so reverse everything to wrap to the smallest.
- Repeats (1 5 1): an EQUAL neighbour is not a dip (`>=`) and an equal number is not bigger (`<=`).
- Brute: 3 numbers give 3 × 2 × 1 = 6 rows, n numbers give n! rows. 100 numbers = 100! rows, so it can't pass LeetCode.

Practise it on **learnwithkiriti.com** (notes, code in 4 languages, a mock interview with Mr. Tock where you choose 5, 10 or 15 minutes like the video, Shelf Bot animates your own code), or next to the video in the Kodee Practice Chrome extension (link in the video description).

See the `pseudocode.md` in each folder. Every program was compiled, run and tested.
