# R1 Optimal: find the dip, swap, reverse the tail
```
pivot = size - 2
while pivot >= 0 and nums[pivot] >= nums[pivot + 1]:
    pivot--                              (walk left past the falling tail)
if pivot >= 0:                           (a dip was found)
    swapWith = size - 1
    while nums[swapWith] <= nums[pivot]:
        swapWith--                       (first bigger number from the right)
    swap nums[pivot] and nums[swapWith]
reverse nums[pivot + 1 .. size - 1]      (the tail is still falling: smallest first)
```
No dip (3 2 1): pivot = -1 and the whole list is reversed, so the biggest arrangement wraps to the smallest.
`>=` and `<=`: an EQUAL neighbour is not a dip and not bigger, so repeats like 1 5 1 -> 5 1 1 work.
Dry run 2 4 5 3 1: dip = 4 (4 < 5), first bigger from the right = 5, swap -> 2 5 4 3 1, reverse 4 3 1 -> 2 5 1 3 4.
O(n) time, O(1) extra space.
