# Longest Consecutive Sequence, online-test style

Video: "Longest Consecutive Sequence" on LearnWithKiriti (Kodee and Mr. Tock). LeetCode 128, Medium.
Taught as an **online coding test**: Round 1 is five minutes from a blank mind to counting every streak once, derived step by step, with a debug-mode dry run after every "Run it". Then two extra-time rounds type the slower ways in the SAME method, and the optimal comes back at the end.

You get a list of whole numbers in any order. Find the length of the longest streak of consecutive numbers (each one exactly one more than the last). The numbers do not have to sit side by side, and a repeat adds nothing. LeetCode asks for O(n) time.
```
[100, 4, 200, 1, 3, 2]            ->  4   (1, 2, 3, 4)
[0, 3, 7, 2, 5, 8, 4, 6, 0, 1]    ->  9   (0 to 8)
[1, 0, 1, 2]                      ->  3   (0, 1, 2: the second 1 adds nothing)
[12, 5, 3, 20, 6, 4, 13, 5]       ->  4   (3, 4, 5, 6)
[]                                ->  0
```

| Folder | Approach | Time | Extra space |
|---|---|---|---|
| `Brute-SearchTheRow/` | From every number, search the whole list for the next one | O(n³) | O(1) |
| `Better-SortAndCount/` | Sort, then walk once | O(n log n) | only what the sort uses |
| `Optimal-StartOfEachStreak/` | A hash set, and count only from the first number of each streak | O(n) on average | O(n) |

## Rebuild it
**If the number just before you is missing, you are the first of a streak. Only then count to the right.**
- With no idea at all: take a number and search the row for the next one, then the next. Up to n starts, n searches each, n looks a search: n × n × n.
- Why do you search again and again? Because nothing is remembered. Put the numbers in a **hash set** once, then ask: is 4 here? One check on average. Repeats fall out too.
- Still n × n: from 3 you count 3, 4, 5, 6. From 4 you count 4, 5, 6 again. The 6 gets counted four times.
- It is all one streak, so count it once, from its first number. How do you know a number is the first? Ask for the number just before it. It is there: skip. It is missing: start counting.
- A loop inside a loop, and still O(n)? Every number asks "is the one before me here?" once, and is counted once, inside its own streak. All the inner loops together make about n steps.
- Go over the **set**, not the list. In the list, a first number that is repeated would be counted again for every copy.

## Watch out
- **Python:** `in` also works on a list, but there it searches the whole list. Ask the set.
- **C++:** use `unordered_set`. The plain `set` keeps the numbers sorted, so every check costs O(log n).
- **JavaScript:** write `for (const number of numbers)`, not `in`. And in the sorting version, `sort()` on its own compares numbers like words (10 before 9), so pass a compare function.
- **Sorting version:** a repeat must change nothing. Starting again at the second 5 of 3, 4, 5, 5, 6 gives 3 instead of 4.

Practise it on **learnwithkiriti.com** (notes, code in 4 languages, a practice editor, a mock interview with Mr. Tock where you choose 5, 10 or 15 minutes like the video, and Shelf Bot animates your own code).

See the `pseudocode.md` in each folder. Every program was compiled, run and tested.
