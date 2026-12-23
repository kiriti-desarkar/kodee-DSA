# Merge Sorted Array, online-test style

Video: "Merge Sorted Array" on LearnWithKiriti (Kodee and Mr. Tock). Arrays series. LeetCode 88, Easy.
Taught as an **online coding test**: Round 1 is five minutes from a blank mind to filling the list from the back, derived step by step, with a debug-mode dry run after every "Run it". Then two extra-time rounds type the slower ways in the SAME method, and the optimal comes back at the end.

Two lists, both sorted. `nums1` has `m` real numbers, then `n` empty seats (LeetCode writes zeros there). `nums2` has `n` numbers. Merge both INSIDE `nums1`, sorted. Nothing is returned.
```
[1, 2, 3, 0, 0, 0], m = 3,  [2, 5, 6], n = 3   ->  [1, 2, 2, 3, 5, 6]
[1], m = 1,  [], n = 0                         ->  [1]
[0], m = 0,  [1], n = 1                        ->  [1]
[2, 5, 9, 12, 0, 0, 0], m = 4,  [1, 7, 8], n = 3  ->  [1, 2, 5, 7, 8, 9, 12]
```

| Folder | Approach | Time | Extra space |
|---|---|---|---|
| `Brute-SlideAndInsert/` | Like playing cards: slide the bigger ones, drop the new one in | O(m × n) | O(1) |
| `Better-HelperList/` | Copy the first list, then fill from the front | O(m + n) | O(m) |
| `Optimal-FillFromTheBack/` | The bigger of the two ends takes the last seat | O(m + n) | O(1) |

## Rebuild it
**The empty seats are at the back, so fill from the back.**
- Slide and insert works, but the 12 moves one seat, then one more, then one more. Can every number move just once?
- Both lists are sorted, so compare the two fronts and let the smaller one take the next seat. Try it on `2 5 9 12 _ _ _` and `1 7 8`: you get `1 1 1 1 1 7 8`. The 1 landed on the 2, and you still needed the 2.
- Which seat is safe to fill? Only an empty one, and those are at the back. Who belongs in the last seat? The biggest number, and it is at the end of one of the two lists.
- So compare the two ends. The bigger one takes the last free seat, then step one seat left.
- Could you cover a number you still need? No. The number of empty seats always equals the count of second-list numbers still waiting.
- When nobody in the second list is waiting, stop: the rest of the first list is already in place.
- The first list can run out first. Check `first >= 0` before you read `nums1[first]`: Java crashes at spot -1, Python quietly reads the LAST number, C++ reads memory outside the list, and JavaScript reads `undefined`.

Practise it on **learnwithkiriti.com** (notes, code in 4 languages, a mock interview with Mr. Tock where you choose 5, 10 or 15 minutes like the video, Shelf Bot animates your own code), or next to the video in the Kodee Practice Chrome extension (link in the video description).

See the `pseudocode.md` in each folder. Every program was compiled, run and tested.
