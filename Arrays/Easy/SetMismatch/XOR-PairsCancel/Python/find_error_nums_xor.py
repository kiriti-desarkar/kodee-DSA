import json


# findErrorNums: the repeating number and the missing number
def findErrorNums(nums):
    # xor 1 to n and every num: pairs cancel, repeating ^ missing is left
    n = len(nums)
    both = 0
    for value in range(1, n + 1):
        both ^= value
    for num in nums:
        both ^= num
    # the lowest 1 bit of both: repeating and missing differ there
    splitBit = both & -both
    # xor each side of the split on its own: one of them per side
    withBit = 0
    withoutBit = 0
    for value in range(1, n + 1):
        if value & splitBit:
            withBit ^= value
        else:
            withoutBit ^= value
    for num in nums:
        if num & splitBit:
            withBit ^= num
        else:
            withoutBit ^= num
    # the one we find in nums is the repeat
    if withBit in nums:
        return [withBit, withoutBit]
    return [withoutBit, withBit]


if __name__ == "__main__":
    print(json.dumps(findErrorNums([1, 2, 2, 4])).replace(',', ', '))
    print(json.dumps(findErrorNums([1, 1])).replace(',', ', '))
    print(json.dumps(findErrorNums([3, 1, 2, 5, 3, 6])).replace(',', ', '))
    print(json.dumps(findErrorNums([5, 2, 7, 8, 1, 3, 2, 6])).replace(',', ', '))
    print(json.dumps(findErrorNums([1, 3, 3])).replace(',', ', '))
    print(json.dumps(findErrorNums([2, 2])).replace(',', ', '))
    print(json.dumps(findErrorNums([3, 2, 2])).replace(',', ', '))
    print(json.dumps(findErrorNums([1, 5, 3, 2, 2])).replace(',', ', '))
