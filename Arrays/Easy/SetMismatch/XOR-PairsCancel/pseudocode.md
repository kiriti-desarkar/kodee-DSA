# R2 XOR: pairs cancel
```
both = 0
for value in 1 … n: both ^= value
for num in nums:    both ^= num                      (pairs cancel: both = repeating ^ missing)
splitBit = both & -both                              (the lowest 1 bit: repeating and missing differ there)
withBit = 0, withoutBit = 0
for value in 1 … n: (value & splitBit ? withBit : withoutBit) ^= value
for num in nums:    (num & splitBit ? withBit : withoutBit) ^= num
if withBit is in nums: return [withBit, withoutBit]  (the one we find in nums is the repeat)
return [withoutBit, withBit]
```
x ^ x = 0, x ^ 0 = x, and the order does not matter. Each group still cancels its pairs, leaving one of the two.
O(n) time, O(1) extra space.
