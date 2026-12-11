# Set Mismatch, online-test style

Video: "Set Mismatch" on LearnWithKiriti (Kodee and Mr. Tock). Arrays series. LeetCode 645, Easy.
Taught as an **online coding test**: Round 1 is five minutes from a blank mind to the optimal (two equations from the sum and the sum of squares, derived step by step from the brute and the count array, not memorised), with a debug-mode dry run after every "Run it". Then three extra-time rounds for XOR, the count array and the brute, typed in the SAME method.

The list should hold every number from 1 to n exactly once, but one number shows up twice and one never shows up. Return `[repeating, missing]`.
```
[1, 2, 2, 4]          ->  [2, 3]
[1, 1]                ->  [1, 2]
[3, 1, 2, 5, 3, 6]    ->  [3, 4]
```

| Folder | Approach | Time | Extra space |
|---|---|---|---|
| `Brute-CountEveryValue/` | For each `value` 1 … n, walk the list with `num` and count its `copies`: 2 = repeating, 0 = missing | O(n²) | O(1) |
| `Better-CountArray/` | One walk into `copiesOf` (n + 1 slots), then walk the slots: 2 copies = repeating, 0 = missing | O(n) | O(n) |
| `XOR-PairsCancel/` | XOR 1 … n and every num: pairs cancel, `both = repeating ^ missing`; split on its lowest set bit, XOR each side; the one found in nums is the repeat | O(n) | O(1) |
| `Optimal-TwoEquations/` | `diff = actualSum - expectedSum = repeating - missing`, `total = (actualSquares - expectedSquares) / diff = repeating + missing`; `repeating = (total + diff) / 2`, `missing = (total - diff) / 2` | O(n) | O(1) |

## Rebuild it
**Two equations, two unknowns.**
- What 1 to n adds up to: n(n + 1) / 2. What the list adds up to is the same, plus the repeat, minus the missing one: actual - expected = repeating - missing.
- One equation is not enough (many pairs differ by the same amount), so do the same with the squares: actual - expected = repeating² - missing² = (repeating - missing)(repeating + missing), the old school a² - b² = (a + b)(a - b).
- Divide by repeating - missing to get repeating + missing. Add the two equations: 2 × repeating. Subtract them: 2 × missing.
- Use long (Java, C++): for n = 10 000 the squares add up to 333,383,335,000, far past int.
- XOR way: x ^ x = 0 and x ^ 0 = x, so XOR-ing 1 … n with the list leaves repeating ^ missing. They differ in at least one bit; the lowest one splits every number into two groups, each holding one of them.
- Better: a count array copiesOf with n + 1 slots (slot 0 stays empty). Brute: count every value with a second walk.

Practise it on **learnwithkiriti.com** (notes, code in 4 languages, a mock interview with Mr. Tock where you choose 5, 10 or 15 minutes like the video, Shelf Bot animates your own code), or next to the video in the Kodee Practice Chrome extension (link in the video description).

See the `pseudocode.md` in each folder. Every program was compiled, run and tested.
