# R2 Better: a running total for every start
```
best = nums[0]
for start = 0 to n-1:
    total = 0
    for end = start to n-1:
        total += nums[end]
        if total > best: best = total
return best
```
When end steps forward the stretch grows by one number, so total keeps its basket: no third loop. O(n²): 45 additions for nine numbers.
