# Better: sort and count

```
sort the list: the streaks now stand side by side
go over the sorted list, spot by spot
    the very first number, or a gap: length starts again at 1
    exactly one more than the one before: one longer
    the same number again: nothing changes
    keep the longest
```
The walk is n steps, but the sort costs O(n log n) time. No set: only the space the sort uses.
