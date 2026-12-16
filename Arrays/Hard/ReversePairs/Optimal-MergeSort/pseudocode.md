# Optimal: merge sort, count first, then merge

```
sortCount(left, right)                     returns the reverse pairs inside, and leaves the part sorted
    one number: return 0
    pairs = sortCount(left half) + sortCount(right half)
    pairs += countAcross                   nothing moves here
    merge the two halves                   no counting here
    return pairs

countAcross
    the finger starts on the first right number
    for each left number, in order
        while the left number is more than double the finger's number: finger steps right
        pairs += how many the finger has passed
```
Left numbers only grow, so the finger never steps back: about n steps per floor, log n floors.
O(n log n) time, O(n) extra space. Compute double in a long (Java, C++).
