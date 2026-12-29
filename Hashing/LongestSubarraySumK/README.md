# Longest Subarray with Sum K, online-test style

Video: "Longest Subarray with Sum K" on LearnWithKiriti (Kodee and Mr. Tock). Medium.
Taught as an **online coding test**: Round 1 is five minutes from a blank mind to one walk with a notebook, derived step by step, with a debug-mode dry run after every "Run it". Then two extra-time rounds type the other ways in the SAME method, and the optimal comes back at the end.

You get a list of whole numbers and a number K. Find the length of the longest stretch of neighbours that adds up to exactly K. Numbers can be negative. No such stretch: return 0.
```
[4, -2, 2, 6, 5, -1, 6],  K = 10    ->  5   (-2, 2, 6, 5, -1)
[10, 5, 2, 7, 1, -10],    K = 15    ->  6   (the whole list)
[-5, 8, -14, 2, 4, 12],   K = -5    ->  5   (the first five)
[10, -10, 20, 30],        K = 5     ->  0
[3, -3, 5],               K = 0     ->  2   (3, -3)
```

| Folder | Approach | Time | Extra space |
|---|---|---|---|
| `Brute-EveryStart/` | From every start, add to the end | O(n²) | O(1) |
| `Better-SlidingWindow/` | Slide a window (only without negative numbers) | O(n) | O(1) |
| `Optimal-NotebookOfTotals/` | One walk, and a hash map of the first place of every total | O(n) on average | O(n) |

## Rebuild it
**Was the total exactly K lower at some earlier place? Then the numbers since that place add up to K.**
- With no idea at all: start at day one and add. Then start at day two, and so on. The same numbers are added again and again: n × n.
- So walk once and never look back. Then all you have at each place is the total so far.
- Total bigger than K? Then cut a first piece off the front, one that adds up to exactly the extra: total minus K. What is left adds up to K.
- It is the partner idea from Two Sum: ask "did I have the total (total minus K) before?" A hash map remembers every total and where it was first seen. The first one, because cutting off less leaves more.
- Do not look back every time. Write a notebook, a **hash map**: total, and the first place it was seen. The first place gives the longest stretch, so never write over it.
- The first line of the notebook is a total of 0 before the first number. Without it, every stretch that begins at the first number is missed.

## Watch out
- **The first line:** without "0, before the first number", `[10, 5, 2, 7, 1, -10]` with K = 15 gives 4 instead of 6.
- **Keep the first place:** writing a total again moves the start to the right, and the stretch gets shorter.
- **C++:** `firstSeen[total - k]` on a missing key quietly adds it with a 0. Ask with `count` first.
- **JavaScript:** ask with `has`, not with `if (firstSeen.get(...))`. The first place is 0, and JavaScript treats 0 like a no.
- **Sliding window:** only for lists without negative numbers. With them, taking a number away can make the total bigger.
- Very big numbers: use a wider type for the total (`long` in Java, `long long` in C++).

Practise it on **learnwithkiriti.com** (notes, code in 4 languages, a practice editor, a mock interview with Mr. Tock where you choose 5, 10 or 15 minutes like the video, and Shelf Bot animates your own code).

See the `pseudocode.md` in each folder. Every program was compiled, run and tested.
