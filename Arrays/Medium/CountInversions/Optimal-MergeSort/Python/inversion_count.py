import json


# inversionCount: count the pairs that are out of order
def inversionCount(arr):
    return sortCount(arr, 0, len(arr) - 1)


# sort left to right, and count its pairs
def sortCount(arr, left, right):
    # one number has no pairs
    if left >= right:
        return 0
    # ask each half the same question
    mid = left + (right - left) // 2
    pairs = sortCount(arr, left, mid)
    pairs += sortCount(arr, mid + 1, right)
    # then count across the two sorted halves
    pairs += mergeCount(arr, left, mid, right)
    return pairs


# merge two sorted halves, counting across them
def mergeCount(arr, left, mid, right):
    merged = []
    leftSpot = left
    rightSpot = mid + 1
    pairs = 0
    # the smaller front goes first
    while leftSpot <= mid and rightSpot <= right:
        if arr[leftSpot] <= arr[rightSpot]:
            merged.append(arr[leftSpot])
            leftSpot += 1
        else:
            # every left number still waiting is bigger
            pairs += mid - leftSpot + 1
            merged.append(arr[rightSpot])
            rightSpot += 1
    # copy the leftovers
    while leftSpot <= mid:
        merged.append(arr[leftSpot])
        leftSpot += 1
    while rightSpot <= right:
        merged.append(arr[rightSpot])
        rightSpot += 1
    # put the sorted numbers back
    arr[left:right + 1] = merged
    return pairs


if __name__ == "__main__":
    print(json.dumps(inversionCount([2, 4, 1, 3, 5])).replace(',', ', '))
    print(json.dumps(inversionCount([2, 3, 4, 5, 6])).replace(',', ', '))
    print(json.dumps(inversionCount([10, 10, 10])).replace(',', ', '))
    print(json.dumps(inversionCount([7, 3, 8, 2, 6, 1])).replace(',', ', '))
    print(json.dumps(inversionCount([2, 6, 4, 9, 4, 7])).replace(',', ', '))
    print(json.dumps(inversionCount([6, 5, 4, 3, 2, 1])).replace(',', ', '))
    print(json.dumps(inversionCount([1])).replace(',', ', '))
