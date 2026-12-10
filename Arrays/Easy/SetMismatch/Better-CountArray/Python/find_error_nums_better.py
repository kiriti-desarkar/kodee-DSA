import json


# findErrorNums: the repeating number and the missing number
def findErrorNums(nums):
    # better: count every number in a slot of its own
    n = len(nums)
    copiesOf = [0] * (n + 1)
    for num in nums:
        copiesOf[num] += 1
    # two copies: the repeat; zero copies: the missing one
    repeating = 0
    missing = 0
    for value in range(1, n + 1):
        if copiesOf[value] == 2:
            repeating = value
        elif copiesOf[value] == 0:
            missing = value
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
