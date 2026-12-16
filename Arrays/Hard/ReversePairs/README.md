# Reverse Pairs, online-test style

Video: "Reverse Pairs" on LearnWithKiriti (Kodee and Mr. Tock). Arrays series. LeetCode 493, Hard.
Taught as an **online coding test**: Round 1 is five minutes from a blank mind to the optimal (merge sort with two passes, derived step by step), with a debug-mode dry run after every "Run it". Then two extra-time rounds type the better way and the brute in the SAME method, and the optimal is submitted.

A pair is a reverse pair when the first number is **more than double** the second: `nums[first] > 2 * nums[second]` with `first < second`. Exactly double doesn't count. Return how many there are.
```
[1, 3, 2, 3, 1]            ->  2
[2, 4, 3, 5, 1]            ->  3
[7, 3, 8, 2, 6, 1]         ->  7
[-5, -5, -5, -5, -5, -5]   ->  15   (-5 is more than -10)
```

| Folder | Approach | Time | Extra space |
|---|---|---|---|
| `Brute-CheckEveryPair/` | Every `first` checks every `second` after it | O(n²) | O(1) |
| `Better-SortedShelf/` | Everyone before me waits on a sorted shelf; binary search finds the first one above double | O(n²) worst case (making room) | O(n) |
| `Optimal-MergeSort/` | Merge sort; count across the two sorted halves first, then merge them | O(n log n) | O(n) |

## Rebuild it
**Two questions, two passes: count first, then merge.**
- The brute asks every later number "is double you less than me?". For one later number, everyone before it gets the same question: so let it ask once.
- Put the numbers before it in order, and the yeses stand together. That is sorting; insertion sort gives the right answer, but making room is n² again.
- Merge sort keeps things sorted cheaply. But counting while merging (the Count Inversions trick) loses pairs: the merge asks "who is smaller?", the count asks "who is more than double?". A right number can leave before a bigger left number has asked about it.
- So split the work: while both halves are sorted and nothing moves, walk one finger over the right half for each left number; everyone it passed is a pair. The finger never steps back, so the walk is about n steps. Then merge as usual.
- `2 * number` can overflow an int: `2L *` in Java, `2LL *` in C++.

Practise it on **learnwithkiriti.com** (notes, code in 4 languages, a mock interview with Mr. Tock where you choose 5, 10 or 15 minutes like the video, Shelf Bot animates your own code), or next to the video in the Kodee Practice Chrome extension (link in the video description).

See the `pseudocode.md` in each folder. Every program was compiled, run and tested.
