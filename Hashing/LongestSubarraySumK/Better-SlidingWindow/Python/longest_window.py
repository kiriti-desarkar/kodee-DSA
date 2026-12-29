import json


# no negative numbers in this version
def longestSubarray(arr, k):
    start = 0
    total = 0
    longest = 0
    for end in range(len(arr)):
        total += arr[end]
        # too much? drop from the left
        while total > k and start <= end:
            total -= arr[start]
            start += 1
        if total == k:
            longest = max(longest, end - start + 1)
    return longest


if __name__ == "__main__":
    print(json.dumps(longestSubarray([4, 1, 2, 6, 3, 1, 5], 10)).replace(',', ', '))
    print(json.dumps(longestSubarray([12, 4, 6], 10)).replace(',', ', '))
    print(json.dumps(longestSubarray([4, 4, 4], 10)).replace(',', ', '))
    print(json.dumps(longestSubarray([0, 0, 5, 0, 0], 5)).replace(',', ', '))
    print(json.dumps(longestSubarray([0, 0, 0], 0)).replace(',', ', '))
