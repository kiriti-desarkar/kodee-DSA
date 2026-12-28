# Optimal: count only from the first number of each streak

```
put every number into a hash set (repeats fall out)
longest starts at 0
for every number in the set
    if the number just before it is missing
        it is the first of a streak: length starts at 1
        while the next number is in the set
            one longer
        keep the longest
```
Every number is looked at once as a possible start, and counted once inside its own streak. So the inner loops together make about n steps: O(n) time on average, O(n) space for the set.
