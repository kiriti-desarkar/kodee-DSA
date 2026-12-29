# Better: slide a window (only when no number is negative)

```
start at the first number, total and longest at 0
for every number, as the right end
    add it to the total
    while the total is more than K
        take the left number away and move start one step right
    is the total exactly K?
        keep the longest
```
Both ends only move to the right, so every number goes in once and out at most once: O(n) time, O(1) extra space.
With a negative number it can be wrong: then taking a number away can make the total bigger.
