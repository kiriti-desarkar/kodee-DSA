# R4 Brute: for every value, walk the whole list
```
repeating = 0, missing = 0
for value in 1 … n:
    copies = 0
    for num in nums:
        if num == value: copies++
    if copies == 2: repeating = value
    elif copies == 0: missing = value
return [repeating, missing]
```
n values, each walks n numbers: O(n²) time, O(1) extra space.
