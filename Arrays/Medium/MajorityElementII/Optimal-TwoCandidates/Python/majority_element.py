import json


# majorityElement: every number that shows up more than n / 3 times
def majorityElement(nums):
    # vote: guess two candidates; a different number takes one vote off each
    candidateA = 0
    votesA = 0
    candidateB = 0
    votesB = 0
    for num in nums:
        if num == candidateA:
            votesA += 1
        elif num == candidateB:
            votesB += 1
        elif votesA == 0:
            candidateA = num
            votesA = 1
        elif votesB == 0:
            candidateB = num
            votesB = 1
        else:
            votesA -= 1
            votesB -= 1
    # check: count the two survivors
    countA = 0
    countB = 0
    for num in nums:
        if num == candidateA:
            countA += 1
        elif num == candidateB:
            countB += 1
    # keep the ones above n / 3
    limit = len(nums) // 3
    result = []
    if countA > limit:
        result.append(candidateA)
    if countB > limit:
        result.append(candidateB)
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
