# Maximum Product Subarray, online-test style

Video: "Maximum Product Subarray" on LearnWithKiriti (Kodee and Mr. Tock). Arrays series. LeetCode 152, Medium.
Taught as an **online coding test**: Round 1 is five minutes from a blank mind to one walk that carries two products, derived step by step, with a debug-mode dry run after every "Run it". Then three extra-time rounds type a second O(n) way, two loops and three loops in the SAME method, and the optimal comes back at the end.

A subarray is a run of neighbours with no gaps. Multiply its numbers to get its product. Return the biggest product of any run (at least one number).
```
[2, 3, -2, 4]               ->   6
[-2, 0, -1]                 ->   0
[3, -2, 4, -1, 2]           ->  48   (the whole row)
[2, -1, -3, 4, -3, 0, 5]    ->  36   (-3 x 4 x -3)
[-5]                        ->  -5
```

| Folder | Approach | Time | Extra space |
|---|---|---|---|
| `Brute-ThreeLoops/` | Try every run, multiply it from scratch | O(n³) | O(1) |
| `Better-TwoLoops/` | Keep the product while the run grows | O(n²) | O(1) |
| `Optimal-BothEnds/` | One product from the left, one from the right, start again after a zero | O(n) | O(1) |
| `Optimal-BiggestAndSmallest/` | Carry the biggest and the smallest product ending here | O(n) | O(1) |

## Rebuild it
**A negative number turns the smallest into the biggest, so carry both.**
- Try every run: three loops. The third loop multiplies the same numbers again and again. Keep the product: two loops.
- Every new start walks to the end again. Can one walk do it? For the biggest SUM you drop a negative total. Try that here and it says 6, when the answer is 48: one more negative would have flipped it back.
- Never drop, then? On `[2, -1, -3, 4, -3, 0, 5]` that says 24, when the answer is 36. At the last -3 you came in with 24, the biggest. You needed -12, the smallest.
- So carry both. Every number has three choices: alone, times the biggest, times the smallest. Keep the biggest and the smallest result.
- Multiply both first, then change them. If `biggest` changes too early, `smallest` uses the wrong one, and that same list says 216.
- A zero wipes both. The next number starts alone.

Practise it on **learnwithkiriti.com** (notes, code in 4 languages, a mock interview with Mr. Tock where you choose 5, 10 or 15 minutes like the video, Shelf Bot animates your own code), or next to the video in the Kodee Practice Chrome extension (link in the video description).

See the `pseudocode.md` in each folder. Every program was compiled, run and tested.
