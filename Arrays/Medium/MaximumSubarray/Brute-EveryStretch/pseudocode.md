# R3 Brute: every stretch, added from scratch
```
best = nums[0]
for start = 0 to n-1:
    for end = start to n-1:
        total = 0
        for cell = start to end:
            total += nums[cell]
        if total > best: best = total
return best
```
Why O(n³): start has n choices, end up to n, and cell walks back up to n every time. 165 additions for nine numbers.
