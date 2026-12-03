# maxSubArray: a running total for every start
def maxSubArray(nums):
    best = nums[0]
    for start in range(len(nums)):
        # each start gets a fresh running total
        total = 0
        for end in range(start, len(nums)):
            total += nums[end]
            if total > best:
                best = total
    return best


# Run it locally: python max_sub_array_better.py
if __name__ == "__main__":
    print(maxSubArray([-2, 1, -3, 4, -1, 2, 1, -5, 4]))
    print(maxSubArray([1]))
    print(maxSubArray([5, 4, -1, 7, 8]))
    print(maxSubArray([-4, -2, -7, -1, -5, -3]))
