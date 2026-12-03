# maxSubArray: Kadane's, one running total, one pass
def maxSubArray(nums):
    # best starts at the first number, never 0
    best = nums[0]
    total = 0
    for num in nums:
        total += num
        if total > best:
            best = total
        # a negative total only hurts what comes next
        if total < 0:
            total = 0
    return best


# Run it locally: python max_sub_array_optimal.py
if __name__ == "__main__":
    print(maxSubArray([-2, 1, -3, 4, -1, 2, 1, -5, 4]))
    print(maxSubArray([1]))
    print(maxSubArray([5, 4, -1, 7, 8]))
    print(maxSubArray([-4, -2, -7, -1, -5, -3]))
