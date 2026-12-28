# Brute: search the row for the next number

```
for every number in the list
    length starts at 1
    search the whole list for the next number
    while it is found
        one longer, and search for the one after
    keep the longest
```
Up to n starts, up to n searches each, up to n looks a search: O(n³) time. No extra list: O(1) extra space.
