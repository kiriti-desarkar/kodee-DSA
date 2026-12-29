# Optimal: a notebook of totals (hash map)

```
notebook: total -> the first place we saw it
write the first line: a total of 0, before the first number
total and longest start at 0
for every number in the list
    add it to the total
    is "total minus K" in the notebook?
        the numbers after that place add up to exactly K: keep the longest
    is this total new?
        write it down with this place (never write over an older one)
```
One walk, and each day one add, one question and at most one new line: O(n) time on average, O(n) space for the notebook.
