import json


# findErrorNums: the repeating number and the missing number
def findErrorNums(nums):
    # what 1 to n should add up to
    n = len(nums)
    expectedSum = n * (n + 1) // 2
    expectedSquares = n * (n + 1) * (2 * n + 1) // 6
    # what nums really adds up to
    actualSum = 0
    actualSquares = 0
    for num in nums:
        actualSum += num
        actualSquares += num * num
    # two equations: repeating - missing, then repeating + missing
    diff = actualSum - expectedSum
    total = (actualSquares - expectedSquares) // diff
    # solve them
    repeating = (total + diff) // 2
    missing = (total - diff) // 2
    return [repeating, missing]


if __name__ == "__main__":
    print(json.dumps(findErrorNums([1, 2, 2, 4])).replace(',', ', '))
    print(json.dumps(findErrorNums([1, 1])).replace(',', ', '))
    print(json.dumps(findErrorNums([3, 1, 2, 5, 3, 6])).replace(',', ', '))
    print(json.dumps(findErrorNums([5, 2, 7, 8, 1, 3, 2, 6])).replace(',', ', '))
    print(json.dumps(findErrorNums([1, 3, 3])).replace(',', ', '))
    print(json.dumps(findErrorNums([2, 2])).replace(',', ', '))
    print(json.dumps(findErrorNums([3, 2, 2])).replace(',', ', '))
    print(json.dumps(findErrorNums([1, 5, 3, 2, 2])).replace(',', ', '))
