# sortColors: three pointers, one pass
def sortColors(nums):
    # low = next 0 spot, high = next 2 spot, mid reads
    low = 0
    mid = 0
    high = len(nums) - 1
    # until the unchecked zone is empty
    while mid <= high:
        if nums[mid] == 0:
            # a 0: swap it to low, both move on
            nums[low], nums[mid] = nums[mid], nums[low]
            low += 1
            mid += 1
        elif nums[mid] == 1:
            # a 1: already in the middle, move on
            mid += 1
        else:
            # a 2: swap it to high, mid checks the new card
            nums[mid], nums[high] = nums[high], nums[mid]
            high -= 1


# Run it locally: python sort_colors_optimal.py
if __name__ == "__main__":
    example1 = [2, 0, 2, 1, 1, 0]
    sortColors(example1)
    print(example1)
    example2 = [2, 0, 1]
    sortColors(example2)
    print(example2)
