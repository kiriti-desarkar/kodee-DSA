# Count Inversions, online-test style

Video: "Count Inversions" on LearnWithKiriti (Kodee and Mr. Tock). Arrays series. GeeksforGeeks, Medium.
Taught as an **online coding test**: Round 1 is five minutes from a blank mind to the optimal (merge sort that counts while it merges, derived step by step from the brute, not memorised), with a debug-mode dry run after every "Run it". Then an extra-time round types the brute in the SAME method and submits the optimal.

A pair is an inversion when the bigger number comes first: `arr[first] > arr[second]` with `first < second`. They don't need to be neighbours, and equal numbers don't count. Return how many there are.
```
[2, 4, 1, 3, 5]       ->  3
[2, 3, 4, 5, 6]       ->  0
[10, 10, 10]          ->  0
[7, 3, 8, 2, 6, 1]    ->  11
```

| Folder | Approach | Time | Extra space |
|---|---|---|---|
| `Brute-CheckEveryPair/` | Every `first` checks every `second` after it; bigger first = one more pair | O(n²) | O(1) |
| `Optimal-MergeSort/` | Merge sort; when a right number goes first, it beats every left number still waiting: `pairs += mid - leftSpot + 1` | O(n log n) | O(n) |

## Rebuild it
**Order is the question, so sort, and count while you sort.**
- Every check asks what is smaller than what: that is order. Sorting fixes exactly the pairs that are wrong way round (neighbour swaps: one swap per inversion), but swaps are still n².
- Use a faster sort. Merge sort cuts the list into halves, sorts and counts each half, then merges.
- In the merge, both halves are sorted. When the right front is smaller than the left front, it is smaller than every left number still waiting: add all of them in one look.
- Left smaller or EQUAL goes first and counts nothing (equal is not an inversion).
- No pair is lost: every pair is either inside one half (counted down there) or across (counted in exactly one merge).
- Count in a long (Java, C++): n numbers have up to n(n - 1)/2 pairs, past two billion for large n.

Practise it on **learnwithkiriti.com** (notes, code in 4 languages, a mock interview with Mr. Tock where you choose 5, 10 or 15 minutes like the video, Shelf Bot animates your own code), or next to the video in the Kodee Practice Chrome extension (link in the video description).

See the `pseudocode.md` in each folder. Every program was compiled, run and tested.
