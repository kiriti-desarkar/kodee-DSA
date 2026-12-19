# Optimal: carry the biggest AND the smallest product

```
best = biggest = smallest = first number
for each number after the first
    timesBiggest  = biggest  times the number      multiply both first
    timesSmallest = smallest times the number
    biggest  = the biggest  of: the number alone, timesBiggest, timesSmallest
    smallest = the smallest of: the number alone, timesBiggest, timesSmallest
    best = the bigger of best and biggest
return best
```
A negative number flips them: the smallest product becomes the biggest. A zero wipes both, and the next number starts alone.
One walk, two numbers to carry: O(n) time, O(1) extra space.
