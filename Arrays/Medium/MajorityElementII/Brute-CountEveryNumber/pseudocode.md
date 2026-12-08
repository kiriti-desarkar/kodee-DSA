# R3 Brute: for each number, walk the whole list and count its copies
```
limit = size / 3
result = []
for num in nums:
    copies = 0
    for other in nums:
        if other == num: copies++
    if copies > limit and num not in result:
        add num to result
return result
```
"Not in result yet": three 1s would otherwise add 1 three times.
O(n²) time, O(1) extra space (the result holds at most two numbers).
