import json


# inversionCount: count the pairs that are out of order
def inversionCount(arr):
    # brute: check every pair
    pairs = 0
    for first in range(len(arr)):
        for second in range(first + 1, len(arr)):
            if arr[first] > arr[second]:
                pairs += 1
    return pairs


if __name__ == "__main__":
    print(json.dumps(inversionCount([2, 4, 1, 3, 5])).replace(',', ', '))
    print(json.dumps(inversionCount([2, 3, 4, 5, 6])).replace(',', ', '))
    print(json.dumps(inversionCount([10, 10, 10])).replace(',', ', '))
    print(json.dumps(inversionCount([7, 3, 8, 2, 6, 1])).replace(',', ', '))
    print(json.dumps(inversionCount([2, 6, 4, 9, 4, 7])).replace(',', ', '))
    print(json.dumps(inversionCount([6, 5, 4, 3, 2, 1])).replace(',', ', '))
    print(json.dumps(inversionCount([1])).replace(',', ', '))
