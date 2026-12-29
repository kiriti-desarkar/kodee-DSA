import json


# try every start, walk to the end
def longestSubarray(arr, k):
    longest = 0
    for start in range(len(arr)):
        total = 0
        for end in range(start, len(arr)):
            total += arr[end]
            if total == k:
                longest = max(longest, end - start + 1)
    return longest


if __name__ == "__main__":
    print(json.dumps(longestSubarray([4, -2, 2, 6, 5, -1, 6], 10)).replace(',', ', '))
    print(json.dumps(longestSubarray([10, 5, 2, 7, 1, -10], 15)).replace(',', ', '))
    print(json.dumps(longestSubarray([-5, 8, -14, 2, 4, 12], -5)).replace(',', ', '))
    print(json.dumps(longestSubarray([10, -10, 20, 30], 5)).replace(',', ', '))
    print(json.dumps(longestSubarray([3, -3, 5], 0)).replace(',', ', '))
    print(json.dumps(longestSubarray([4, -1, 6, 2, 3], 10)).replace(',', ', '))
