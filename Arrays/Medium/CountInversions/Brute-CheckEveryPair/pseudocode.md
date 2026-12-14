# R2 Brute: every number checks every number after it
```
pairs = 0
for first in 0 … size - 1:
    for second in first + 1 … size - 1:
        if arr[first] > arr[second]: pairs++
return pairs
```
Six numbers: 5 + 4 + 3 + 2 + 1 = 15 checks; twenty numbers: 190. O(n²) time, O(1) extra space.
