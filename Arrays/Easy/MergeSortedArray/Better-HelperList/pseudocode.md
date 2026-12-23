# Better: a helper list, fill from the front

```
copy the real numbers of the first list into a helper
start at the first number of each list, and at the first seat
until every seat is full
    the smaller one takes the seat
    (if one list is finished, the other one goes in)
    next seat, one step right
```
The helper keeps the first list safe, so filling from the front covers nothing you need. Every number is placed once: O(m + n) time. The helper holds m numbers: O(m) extra space.
