# Optimal, second way: one product from each end

```
best = first number
fromLeft = 1, fromRight = 1
for each step
    fromLeft  = fromLeft  times the next number from the left
    fromRight = fromRight times the next number from the right
    best = the biggest of best, fromLeft, fromRight
    a product that became 0 starts again from 1
return best
```
Between two zeros: an even number of negatives means the whole piece wins. An odd number means one negative must go, and the best piece then starts at the left end or stops at the right end.
One walk: O(n) time, O(1) extra space.
