# R3 Brute: just Merge Sort
```
sortColors: mergeSort(nums)
mergeSort: sliceMerge(nums, 0, last)
sliceMerge(start, end):
    one number left (start >= end)? return
    middle = start + (end - start) / 2
    sliceMerge(start, middle); sliceMerge(middle + 1, end)
    merge(start, middle, end)
merge(start, middle, end):
    temp pile of size end - start + 1
    a finger on each half: left = start, right = middle + 1, spot = 0
    copy the smaller front into temp (ties take the left)
    copy the leftovers
    copy temp back into nums, from start: nums[start + copy] = temp[copy]
```
Ask first: a sorting problem? Ask if the built-in sort is allowed (`Arrays.sort(nums)`, `nums.sort()`, `sort(nums.begin(), nums.end())`, `nums.sort((a, b) => a - b)`). Here it is not, so write the fastest sort you know.
JavaScript trap: `sort()` without a compare function sorts numbers as text (`[10, 2, 1].sort()` gives `[1, 10, 2]`).

Derivation from the name: Merge = join two sorted piles, smaller front first. But one messy pile is not two sorted piles, so slice it in half again and again until one number is left (one number is always sorted), then merge back up.

Why `start + (end - start) / 2` and not `(start + end) / 2`: if start and end are both huge, `start + end` is too big for an `int` (Java, C++); it overflows and middle turns negative. Python integers never overflow; JavaScript uses `Math.floor` for the division.

Why `start + copy`: temp holds only this piece, starting at 0, but the piece lives at `start` in nums.

Dry run on example 1, `[2, 0, 2, 1, 1, 0]`: slice to `[2] [0] [2] | [1] [1] [0]`, merge `[0, 2] [2]` into `[0, 2, 2]` and `[1, 1] [0]` into `[0, 1, 1]`, then `[0, 2, 2] + [0, 1, 1]` into `[0, 0, 1, 1, 2, 2]`.

Complexity: O(n log n) time (every level of slicing copies all n numbers, about log n levels). O(n) extra space for temp.
