import json


# length of the longest streak
def longestConsecutive(nums):
    # a set: repeats fall out
    numbers = set(nums)
    longest = 0
    # go over the set, not the list
    for number in numbers:
        # no number before it? start here
        if number - 1 not in numbers:
            # count to the right
            length = 1
            while number + length in numbers:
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
