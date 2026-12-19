# Brute: try every run, multiply it from scratch

```
best = first number
for first over the whole list
    for last from first to the end
        product = 1
        for spot from first to last
            product = product times nums[spot]
        best = the bigger of best and product
return best
```
n places to start, up to n places to end, up to n numbers to multiply: O(n³) time, O(1) extra space.
