import json


# majorityElement: every number that shows up more than n / 3 times
def majorityElement(nums):
    # keep the ones above n / 3
    limit = len(nums) // 3
    result = []
    # better: a map counts every number; add it as it passes the limit
    copiesOf = {}
    for num in nums:
        copies = copiesOf.get(num, 0) + 1
        copiesOf[num] = copies
        if copies == limit + 1:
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
