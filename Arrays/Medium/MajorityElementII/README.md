# Majority Element II, online-test style

Video: "Majority Element II" on LearnWithKiriti (Kodee and Mr. Tock). Arrays series. LeetCode 229, Medium.
Taught as an **online coding test**: Round 1 is five minutes from a blank mind to the optimal (two candidates, derived step by step from the brute and the map, not memorised), with a debug-mode dry run after every "Run it". Then a follow-up on the order of the checks, and two extra-time rounds for the better and brute ideas, typed in the SAME method.

Return every number that shows up more than ⌊n / 3⌋ times, in any order.
```
[3, 2, 3]                   ->  [3]
[1]                         ->  [1]
[1, 2]                      ->  [1, 2]
[1, 1, 1, 3, 3, 2, 2, 2]    ->  [1, 2]
```

| Folder | Approach | Time | Extra space |
|---|---|---|---|
| `Brute-CountEveryNumber/` | For each `num`, walk the list with `other` and count its `copies`; add it if over the `limit` and not added yet | O(n²) | O(1) |
| `Better-Hashing/` | One map `copiesOf`; add a number the moment its copies reach `limit + 1` | O(n) | O(n) |
| `Optimal-TwoCandidates/` | Vote with two candidates (`candidateA`, `candidateB`); three different numbers cancel; count the two survivors again | O(n) | O(1) |

## Rebuild it
**Guess two. Three different cancel. Count the survivors.**
- More than n / 3 each: at most TWO numbers can win (three would need more than n numbers).
- Keep two candidates with votes. The same number again: one more vote. A free podium (0 votes): the new number takes it.
- A number different from both: one vote off each. Three different numbers cancel out.
- A real winner has more copies than there can be cancels, so it ends on a podium. A wrong guess runs out of votes and leaves.
- Survivors are not always winners, so count the two again and keep the ones above n / 3.
- Order matters: check "same as A / same as B" before "zero votes", or one number can sit on both podiums (1 1 2 2 2 would give just [2]).
- Better: a map from number to copies, add at `limit + 1` so it is added once. Brute: count every number with a second walk.

Practise it on **learnwithkiriti.com** (notes, code in 4 languages, a mock interview with Mr. Tock where you choose 5, 10 or 15 minutes like the video, Shelf Bot animates your own code), or next to the video in the Kodee Practice Chrome extension (link in the video description).

See the `pseudocode.md` in each folder. Every program was compiled, run and tested.
