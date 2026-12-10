# R3 Better: a count array
```
copiesOf = n + 1 zeros                               (slot 0 stays empty, slot n exists)
for num in nums: copiesOf[num]++
repeating = 0, missing = 0
for value in 1 … n:
    if copiesOf[value] == 2: repeating = value
    elif copiesOf[value] == 0: missing = value
return [repeating, missing]
```
O(n) time, O(n) extra space.
