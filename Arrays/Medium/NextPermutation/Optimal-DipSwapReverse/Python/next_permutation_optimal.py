# nextPermutation: the next bigger arrangement, in place
def nextPermutation(nums):
    # pivot = from the right, the first number smaller than its right neighbour
    pivot = len(nums) - 2
    while pivot >= 0 and nums[pivot] >= nums[pivot + 1]:
        pivot -= 1
    # a pivot? swap it with the first bigger number from the right
    if pivot >= 0:
        swapWith = len(nums) - 1
        while nums[swapWith] <= nums[pivot]:
            swapWith -= 1
        nums[pivot], nums[swapWith] = nums[swapWith], nums[pivot]
    # the tail is still falling: reverse it, smallest first
    left = pivot + 1
    right = len(nums) - 1
    while left < right:
        nums[left], nums[right] = nums[right], nums[left]
        left += 1
        right -= 1


# Run it locally: python next_permutation_optimal.py
if __name__ == "__main__":
    nums = [1, 2, 3]
    nextPermutation(nums)
    print(nums)
    nums = [3, 2, 1]
    nextPermutation(nums)
    print(nums)
    nums = [1, 1, 5]
    nextPermutation(nums)
    print(nums)
    nums = [2, 4, 5, 3, 1]
    nextPermutation(nums)
    print(nums)
