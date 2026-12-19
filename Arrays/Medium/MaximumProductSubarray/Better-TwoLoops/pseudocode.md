# Better: keep the product while the run grows

```
best = first number
for first over the whole list
    product = 1
    for last from first to the end
        product = product times nums[last]
        best = the bigger of best and product
return best
```
One more number in the run is one more multiplication, so nobody walks back to the start: O(n²) time, O(1) extra space.
