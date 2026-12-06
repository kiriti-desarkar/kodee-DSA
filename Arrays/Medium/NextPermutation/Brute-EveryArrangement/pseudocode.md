# R3 Brute: every arrangement, sorted, take the next row
```
rows = every arrangement of nums      (buildRows: every number takes a turn in each place)
sort rows, smallest first
answer = rows[0]                      (wrap to the smallest if nothing is bigger)
for row in rows:
    if row > nums:                    (the first different number decides)
        answer = row
        stop
copy answer into nums
```
3 numbers = 3 x 2 x 1 = 6 rows; n numbers = n! rows. 100 numbers = 100! rows: it never finishes, so it can't pass LeetCode.
With repeats some rows are equal; the first row strictly bigger is still the answer.
O(n! * n) time and space.
