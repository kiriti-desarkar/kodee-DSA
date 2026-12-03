# maxSubArray: every stretch, added from scratch
def maxSubArray(nums):
    best = nums[0]
    for start in range(len(nums)):
        for end in range(start, len(nums)):
            # add the stretch start..end from scratch
            total = 0
            for cell in range(start, end + 1):
                total += nums[cell]
            if total > best:
                best = total
    return best


# Run it locally: python max_sub_array_brute.py
if __name__ == "__main__":
    print(maxSubArray([-2, 1, -3, 4, -1, 2, 1, -5, 4]))
    print(maxSubArray([1]))
    print(maxSubArray([5, 4, -1, 7, 8]))
    print(maxSubArray([-4, -2, -7, -1, -5, -3]))
