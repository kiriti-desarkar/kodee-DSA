# R2 Better: find the dip, swap, sort the tail
```
pivot = first dip from the right (as in the optimal)
if pivot >= 0:
    swap nums[pivot] with the first bigger number from the right
sort nums[pivot + 1 .. size - 1], smallest first
```
Correct, but the tail after the swap is already falling, so a reverse (O(n)) does the same job as the sort.
O(n log n) time for the sort, O(1) extra space (library sorts of a primitive range work in place).
