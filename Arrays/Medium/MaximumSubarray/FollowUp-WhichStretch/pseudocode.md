# Follow-up: which stretch gives the answer?
```
best = nums[0]; total = 0
start = 0; bestStart = 0; bestEnd = 0
for end = 0 to n-1:
    total += nums[end]
    if total > best: best = total; bestStart = start; bestEnd = end
    if total < 0: total = 0; start = end + 1
return [bestStart, bestEnd]
```
A new stretch starts right after a drop; a new record means the stretch you're on is now the best one. Example 1 -> [3, 6] = 4, -1, 2, 1.
