import json


# longest stretch that adds up to k
def longestSubarray(arr, k):
    # total -> the first place we saw it
    # a total of 0, before the first number
    first_seen = {0: -1}
    total = 0
    longest = 0
    for end in range(len(arr)):
        total += arr[end]
        # was the total k lower before?
        if total - k in first_seen:
            longest = max(longest, end - first_seen[total - k])
        # keep only the first place
        if total not in first_seen:
            first_seen[total] = end
    return longest


if __name__ == "__main__":
    print(json.dumps(longestSubarray([4, -2, 2, 6, 5, -1, 6], 10)).replace(',', ', '))
    print(json.dumps(longestSubarray([10, 5, 2, 7, 1, -10], 15)).replace(',', ', '))
    print(json.dumps(longestSubarray([-5, 8, -14, 2, 4, 12], -5)).replace(',', ', '))
    print(json.dumps(longestSubarray([10, -10, 20, 30], 5)).replace(',', ', '))
    print(json.dumps(longestSubarray([3, -3, 5], 0)).replace(',', ', '))
    print(json.dumps(longestSubarray([4, -1, 6, 2, 3], 10)).replace(',', ', '))
