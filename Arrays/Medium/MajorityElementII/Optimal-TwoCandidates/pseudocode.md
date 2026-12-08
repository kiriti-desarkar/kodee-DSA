# R1 Optimal: two candidates (Boyer-Moore voting, extended to two)
```
candidateA = 0, votesA = 0, candidateB = 0, votesB = 0
for num in nums:                              (vote)
    if num == candidateA:   votesA++          (same number: one more vote)
    elif num == candidateB: votesB++
    elif votesA == 0:       candidateA = num, votesA = 1   (free podium: take it)
    elif votesB == 0:       candidateB = num, votesB = 1
    else:                   votesA--, votesB--             (three different numbers cancel)
countA = 0, countB = 0
for num in nums:                              (check: count the two survivors)
    if num == candidateA:   countA++
    elif num == candidateB: countB++
limit = size / 3
result = []
if countA > limit: add candidateA
if countB > limit: add candidateB
return result
```
At most two numbers can show up more than n / 3 times (three of them would need more than n numbers).
A real winner has more votes than there can be cancels, so it survives; a survivor is not always a winner ([1, 2, 3, 1, 2, 3] leaves 1 and 2, each only twice), so count again.
Same-number checks come BEFORE the zero-vote checks: otherwise one number can sit on both podiums (1 1 2 2 2 gives just [2]).
O(n) time, O(1) extra space.
