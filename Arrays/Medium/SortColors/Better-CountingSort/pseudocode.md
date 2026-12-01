# R2 Better: count, then write back (counting sort)
```
count0 = count1 = count2 = 0
for each scan over nums:
    add 1 to the counter of nums[scan]
write = 0
count0 times: nums[write] = 0, write up
count1 times: nums[write] = 1, write up
count2 times: nums[write] = 2, write up
```
Derivation: Merge Sort sorts ANY numbers. What is special about this input? Only three values. A 0 is a 0 and a 1 is a 1, just like the zeros in Move Zeros, which were simply filled in at the end. So the only question is: how many zeros, ones and twos are there? Count them, then write them back from the front. That idea is counting sort.

Dry run on example 1, `[2, 0, 2, 1, 1, 0]`: count0 = 2, count1 = 2, count2 = 2. Write back: `[0, 0, _, _, _, _]`, then `[0, 0, 1, 1, _, _]`, then `[0, 0, 1, 1, 2, 2]`.
Example 2, `[2, 0, 1]`: one of each, written back as `[0, 1, 2]`.

Cost with 20 tiles: Merge Sort copies all 20 at about 5 levels (about 100 moves). Counting reads 20 and writes 20: 40.

Complexity: O(n) time, but two passes (one to count, one to write). O(1) extra space (three counters).
