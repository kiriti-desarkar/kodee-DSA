import json


# majorityElement: every number that shows up more than n / 3 times
def majorityElement(nums):
    # keep the ones above n / 3
    limit = len(nums) // 3
    result = []
    # brute: for each number, walk the whole list and count its copies
    for num in nums:
        copies = 0
        for other in nums:
            if other == num:
                copies += 1
        # more than the limit, and not added yet? add it
        if copies > limit and num not in result:
            result.append(num)
    return result


if __name__ == "__main__":
    print(json.dumps(majorityElement([3, 2, 3])).replace(',', ', '))
    print(json.dumps(majorityElement([1])).replace(',', ', '))
    print(json.dumps(majorityElement([1, 2])).replace(',', ', '))
    print(json.dumps(majorityElement([1, 1, 1, 3, 3, 2, 2, 2])).replace(',', ', '))
    print(json.dumps(majorityElement([1, 1, 2, 2, 2])).replace(',', ', '))
    print(json.dumps(majorityElement([0, 0, 0])).replace(',', ', '))
    print(json.dumps(majorityElement([1, 2, 3, 1, 2, 3])).replace(',', ', '))
    print(json.dumps(majorityElement([1, 2, 3, 3, 3, 3])).replace(',', ', '))
