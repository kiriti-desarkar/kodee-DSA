# R1 Optimal: two equations (sum and sum of squares)
```
n = size
expectedSum = n * (n + 1) / 2                        (what 1 to n should add up to)
expectedSquares = n * (n + 1) * (2n + 1) / 6
actualSum = 0, actualSquares = 0                     (what nums really adds up to)
for num in nums:
    actualSum += num
    actualSquares += num * num
diff = actualSum - expectedSum                       (= repeating - missing)
total = (actualSquares - expectedSquares) / diff     (= repeating + missing)
repeating = (total + diff) / 2
missing = (total - diff) / 2
return [repeating, missing]
```
repeating² - missing² = (repeating - missing)(repeating + missing) (the old school a² - b² = (a + b)(a - b)), so dividing by diff gives repeating + missing. diff is never 0 (the repeat and the missing number differ).
Use long for the sums in Java and C++: for n = 10 000 the squares add up to 333,383,335,000.
O(n) time, O(1) extra space.
