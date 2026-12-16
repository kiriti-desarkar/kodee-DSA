# Better: everyone before me waits on a sorted shelf

```
shelf = empty, pairs = 0
for each number, left to right
    above = first spot on the shelf holding more than double the number   (binary search)
    pairs += how many stand from above to the end
    put the number in its place, so the shelf stays sorted
return pairs
```
Binary search: ask the middle one. Above the limit? So is everyone after it: look left. Not above? Look right.

Each search is about log n questions, but putting a number in its place can move everyone already there: O(n²) time in the worst case, O(n) extra space.
