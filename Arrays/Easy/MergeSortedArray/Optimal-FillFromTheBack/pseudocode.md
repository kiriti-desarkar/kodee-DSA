# Optimal: fill from the back

```
first starts on the last real number of the first list
second starts on the last number of the second list
seat starts on the very last seat
while anyone in the second list is waiting
    if the first list still has a number, and it is bigger
        it takes the seat, first steps left
    otherwise
        the second list's number takes the seat, second steps left
    next seat, one step left
```
The empty seats always match the numbers still waiting, so nothing you need is ever covered. Every number is placed at most once: O(m + n) time, O(1) extra space.
