# maxSubArrayRange: Kadane's + where the best stretch starts and ends
def maxSubArrayRange(nums):
    best = nums[0]
    total = 0
    # start = where the current stretch began
    start = best_start = best_end = 0
    for end in range(len(nums)):
        total += nums[end]
        if total > best:
            best = total
            best_start, best_end = start, end
        # after a drop, the next stretch starts on the next number
        if total < 0:
            total = 0
            start = end + 1
    return [best_start, best_end]


# Run it locally: python max_sub_array_range.py
if __name__ == "__main__":
    print(maxSubArrayRange([-2, 1, -3, 4, -1, 2, 1, -5, 4]))
    print(maxSubArrayRange([1]))
    print(maxSubArrayRange([5, 4, -1, 7, 8]))
    print(maxSubArrayRange([-4, -2, -7, -1, -5, -3]))
