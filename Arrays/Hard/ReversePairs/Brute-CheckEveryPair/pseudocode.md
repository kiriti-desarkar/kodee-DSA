# Brute: check every pair

```
pairs = 0
for first over the whole list
    for second over everyone after first
        if nums[first] is more than double nums[second]
            pairs += 1
return pairs
```
Each of the n numbers checks up to n - 1 others: O(n²) time, O(1) extra space.
