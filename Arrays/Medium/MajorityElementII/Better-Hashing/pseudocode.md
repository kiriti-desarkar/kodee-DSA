# R2 Better: hashing, one map from number to copies
```
limit = size / 3
result = []
copiesOf = empty map
for num in nums:
    copies = copiesOf[num] (0 if missing) + 1
    copiesOf[num] = copies
    if copies == limit + 1:      (just passed the limit: add it, exactly once)
        add num to result
return result
```
`==` (not `>`) adds each answer once, the moment it passes the limit ([0, 0, 0] gives [0], not [0, 0]).
O(n) time, O(n) extra space (one row per different number).
