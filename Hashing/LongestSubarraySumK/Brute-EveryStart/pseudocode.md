# Brute: try every start

```
longest starts at 0
for every start
    total goes back to 0
    walk from that start to the end
        add the number
        is the total exactly K?
            keep the longest
```
n starts, and up to n steps from each: O(n²) time. Nothing is written down: O(1) extra space.
