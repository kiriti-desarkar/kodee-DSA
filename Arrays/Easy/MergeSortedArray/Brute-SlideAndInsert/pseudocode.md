# Brute: slide and insert, like playing cards

```
take the numbers of the second list, one by one
    start at the next empty seat
    while the number before that seat is bigger
        slide it one seat right
        step one seat left
    now the number goes in
```
Each of the n new numbers can push the whole first list: O(m × n) time, O(1) extra space.
