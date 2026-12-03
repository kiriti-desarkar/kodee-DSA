# R1 Optimal: Kadane's algorithm
```
best = nums[0]
total = 0
for num in nums:
    total += num                    (add it)
    if total > best: best = total   (record it)
    if total < 0: total = 0         (drop the negative)
return best
```
Derived from the better loop's table: the best stretch ending at a number = the best ending just before it + this number, unless that carry is negative.
Order matters: add, record, THEN drop, so an all-negative array still answers its biggest number (best starts at nums[0], never 0).
