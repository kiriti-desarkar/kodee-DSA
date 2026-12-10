import json


# findErrorNums: the repeating number and the missing number
def findErrorNums(nums):
    # brute: for every value, walk the whole list and count its copies
    n = len(nums)
    # two copies: the repeat; zero copies: the missing one
    repeating = 0
    missing = 0
    for value in range(1, n + 1):
        copies = 0
        for num in nums:
            if num == value:
                copies += 1
        if copies == 2:
            repeating = value
        elif copies == 0:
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
