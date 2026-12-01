# Sort Colors (online-test style)

Video: "Sort Colors" on LearnWithKiriti (Kodee and Mr. Tock). Arrays series. LeetCode 75, Medium.
Taught as an **online coding test**, best answer first: Round 1 is a 5-minute test (brute and better explained, the optimal coded), Round 2 codes the better idea, Round 3 codes the brute.

`nums` holds only `0`, `1` and `2`. Sort it **in place** (zeros, then ones, then twos) **without the library sort**.
```
nums = [2, 0, 2, 1, 1, 0]   ->   [0, 0, 1, 1, 2, 2]
nums = [2, 0, 1]            ->   [0, 1, 2]
```

| Folder | Approach | Time | Extra space |
|---|---|---|---|
| `Optimal-DutchNationalFlag/` | Three pointers: `low` (front wall, next 0 spot), `high` (back wall, next 2 spot), `mid` reads. A 0 swaps to low (both up), a 1 steps on, a 2 swaps to high (high down, mid stays). Stop when mid passes high | O(n), one pass | O(1) |
| `Better-CountingSort/` | Count `count0`, `count1`, `count2`, then `write` them back from the front | O(n), two passes | O(1) |
| `Brute-MergeSort/` | Merge Sort: `sliceMerge` to one number, then `merge` with a `temp` pile and copy back from `start` | O(n log n) | O(n) |

## Rebuild it
**Zeros to low, twos to high, ones stay put, mid moves by.**
- Where does it come from? Move Zeros split two kinds of value with one wall and two pointers. Three kinds need two walls: `low` at the front, `high` at the back, and `mid` reads between them.
- Four zones at every moment: zeros `[0 .. low)`, ones `[low .. mid)`, unchecked `[mid .. high]`, twos `(high .. end]`. When the unchecked zone is empty (`mid > high`), the array is sorted.
- Why does mid stay after swapping with high? The card from `high` has never been checked. Why does mid move after swapping with low? The card from `low` is a 1 that mid already passed.
- The loop runs while `mid <= high`, not `mid < high`: the last unchecked card (`mid == high`) still needs a look.
- C++: `(int) nums.size() - 1` so `high` is a signed int (an unsigned `size() - 1` on an empty vector wraps to a huge number).
- Counting sort is the stepping stone: same O(n), but it reads the array twice. The three pointers do it in one read.
- Brute: ask for the built-in sort first. When it is not allowed, Merge Sort is the fastest sort you can write from its name; compute the middle as `start + (end - start) / 2` so `start + end` cannot overflow.

Practise it on **learnwithkiriti.com** (notes, code in 4 languages, a mock interview with Mr. Tock, Shelf Bot animates your own code), or next to the video in the Kodee Practice Chrome extension (link in the video description).

See the `pseudocode.md` in each folder. Every program was compiled, run and tested.
