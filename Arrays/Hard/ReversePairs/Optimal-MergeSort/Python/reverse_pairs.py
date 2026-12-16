import json


# reversePairs: count the pairs where the first is more than double the second
def reversePairs(nums):
    return sortCount(nums, 0, len(nums) - 1)

# sort left to right, and count its pairs
def sortCount(nums, left, right):
    # one number has no pairs
    if left >= right:
        return 0
    # ask each half the same question
    mid = left + (right - left) // 2
    pairs = sortCount(nums, left, mid)
    pairs += sortCount(nums, mid + 1, right)
    # first count across, then merge
    pairs += countAcross(nums, left, mid, right)
    mergeHalves(nums, left, mid, right)
    return pairs

# count only: nothing moves
def countAcross(nums, left, mid, right):
    pairs = 0
    rightSpot = mid + 1
    for leftSpot in range(left, mid + 1):
        # walk while the left number is more than double
        while rightSpot <= right and nums[leftSpot] > 2 * nums[rightSpot]:
            rightSpot += 1
        # everyone the finger passed is a pair
        pairs += rightSpot - (mid + 1)
    return pairs

# merge two sorted halves, no counting
def mergeHalves(nums, left, mid, right):
    merged = []
    leftSpot = left
    rightSpot = mid + 1
    for spot in range(right - left + 1):
        # the smaller front goes first
        if rightSpot > right or (leftSpot <= mid and nums[leftSpot] <= nums[rightSpot]):
            merged.append(nums[leftSpot])
            leftSpot += 1
        else:
            merged.append(nums[rightSpot])
            rightSpot += 1
    # put the sorted numbers back
    nums[left:right + 1] = merged


if __name__ == "__main__":
    print(json.dumps(reversePairs([1, 3, 2, 3, 1])).replace(',', ', '))
    print(json.dumps(reversePairs([2, 4, 3, 5, 1])).replace(',', ', '))
    print(json.dumps(reversePairs([7, 3, 8, 2, 6, 1])).replace(',', ', '))
    print(json.dumps(reversePairs([9, 4, 5, 2, 8, 3])).replace(',', ', '))
    print(json.dumps(reversePairs([11, 10, 9, 8, 7, 6])).replace(',', ', '))
    print(json.dumps(reversePairs([-5, -5, -5, -5, -5, -5])).replace(',', ', '))
    print(json.dumps(reversePairs([2147483647, 2147483647])).replace(',', ', '))
    print(json.dumps(reversePairs([1])).replace(',', ', '))
