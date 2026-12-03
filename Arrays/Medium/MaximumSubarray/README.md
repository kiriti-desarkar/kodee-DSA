# Maximum Subarray (Kadane's Algorithm), online-test style

Video: "Maximum Subarray" on LearnWithKiriti (Kodee and Mr. Tock). Arrays series, episode 20. LeetCode 53, Medium.
Taught as an **online coding test**: Round 1 is five minutes from a blank mind to Kadane's (derived, not memorised), then a follow-up and two bonus rounds for the better and brute ideas.

Return the biggest total of a stretch of numbers next to each other (a non-empty subarray).
```
nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]   ->   6      (4 + -1 + 2 + 1)
```

| Folder | Approach | Time | Extra space |
|---|---|---|---|
| `Brute-EveryStretch/` | `start`, `end`, and `cell` walks start..end adding from scratch | O(n³) | O(1) |
| `Better-RunningTotalPerStart/` | `start`, then `end` grows the stretch and `total` keeps its running sum | O(n²) | O(1) |
| `Optimal-Kadane/` | One walk: add it, record it, drop a negative total | O(n) | O(1) |
| `FollowUp-WhichStretch/` | Kadane's + `start` (moves after a drop) and `bestStart`/`bestEnd` (copied on a record) | O(n) | O(1) |

## Rebuild it
**Add it. Record it. Drop the negative.**
- The brute re-adds every stretch from scratch: when `end` steps, the stretch only grows by ONE number, so keep the total (better, O(n²)).
- The better loop writes one row of running totals per start. Flip the question: where does the stretch END? The best stretch ending here = the best ending just before + this number, unless that carry is negative.
- So one total walks once; a negative total only hurts what comes next: drop it.
- best starts at the FIRST number, not 0: with every number negative, 0 would be a wrong answer (0 isn't in the array).
- Record before you drop, so a lone negative can still be the answer.
- Which stretch? A new stretch starts right after a drop; a new record means the stretch you're on is the best one.

Practise it on **learnwithkiriti.com** (notes, code in 4 languages, a mock interview with Mr. Tock, Shelf Bot animates your own code), or next to the video in the Kodee Practice Chrome extension (link in the video description).

See the `pseudocode.md` in each folder. Every program was compiled, run and tested.
