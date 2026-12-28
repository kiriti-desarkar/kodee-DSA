import json


# length of the longest streak
def longestConsecutive(nums):
    # sort: the streaks now stand side by side
    nums.sort()
    longest = 0
    length = 0
    # go over the sorted list
    for spot in range(len(nums)):
        # look at the one before: a repeat changes nothing
        if spot == 0 or nums[spot] > nums[spot - 1] + 1:
            # a gap: start again
            length = 1
        elif nums[spot] == nums[spot - 1] + 1:
            length += 1
        # keep the longest
        longest = max(longest, length)
    return longest


if __name__ == "__main__":
    print(json.dumps(longestConsecutive([100, 4, 200, 1, 3, 2])).replace(',', ', '))
    print(json.dumps(longestConsecutive([0, 3, 7, 2, 5, 8, 4, 6, 0, 1])).replace(',', ', '))
    print(json.dumps(longestConsecutive([1, 0, 1, 2])).replace(',', ', '))
    print(json.dumps(longestConsecutive([12, 5, 3, 20, 6, 4, 13, 5])).replace(',', ', '))
    print(json.dumps(longestConsecutive([3, 3, 3, 4, 5, 6])).replace(',', ', '))
    print(json.dumps(longestConsecutive([0, -2, 1, -1, 3])).replace(',', ', '))
    print(json.dumps(longestConsecutive([])).replace(',', ', '))
