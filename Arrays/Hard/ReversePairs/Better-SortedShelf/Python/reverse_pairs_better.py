import json


from bisect import bisect_right, insort

# reversePairs: count the pairs where the first is more than double the second
def reversePairs(nums):
    # better: everyone before me waits on a sorted shelf
    shelf = []
    pairs = 0
    for number in nums:
        # everyone above double is a pair
        pairs += len(shelf) - bisect_right(shelf, 2 * number)
        # put the number in its place
        insort(shelf, number)
    return pairs


if __name__ == "__main__":
    print(json.dumps(reversePairs([1, 3, 2, 3, 1])).replace(',', ', '))
    print(json.dumps(reversePairs([2, 4, 3, 5, 1])).replace(',', ', '))
    print(json.dumps(reversePairs([7, 3, 8, 2, 6, 1])).replace(',', ', '))
    print(json.dumps(reversePairs([9, 4, 5, 2, 8, 3])).replace(',', ', '))
    print(json.dumps(reversePairs([11, 10, 9, 8, 7, 6])).replace(',', ', '))
    print(json.dumps(reversePairs([-5, -5, -5, -5, -5, -5])).replace(',', ', '))
    print(json.dumps(reversePairs([2147483647, 2147483647])).replace(',', ', '))
    print(json.dumps(reversePairs([1])).replace(',', ', '))
