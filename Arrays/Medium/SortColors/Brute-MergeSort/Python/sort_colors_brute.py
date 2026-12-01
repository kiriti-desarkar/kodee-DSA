# sortColors: just Merge Sort
def sortColors(nums):
    mergeSort(nums)


# slice and merge the whole range
def mergeSort(nums):
    start = 0
    end = len(nums) - 1
    sliceMerge(nums, start, end)


def sliceMerge(nums, start, end):
    # slice till one number is left
    if start >= end:
        return
    # find the middle
    middle = start + (end - start) // 2
    # slice left, slice right
    sliceMerge(nums, start, middle)
    sliceMerge(nums, middle + 1, end)
    # merge the two sorted halves
    merge(nums, start, middle, end)


# merge: temp pile, a finger on each half
def merge(nums, start, middle, end):
    temp = []
    left = start
    right = middle + 1
    # copy the smaller front into temp
    while left <= middle and right <= end:
        if nums[left] <= nums[right]:
            temp.append(nums[left])
            left += 1
        else:
            temp.append(nums[right])
            right += 1
    # copy the leftovers
    while left <= middle:
        temp.append(nums[left])
        left += 1
    while right <= end:
        temp.append(nums[right])
        right += 1
    # copy temp back into nums, from start
    nums[start:end + 1] = temp


# Run it locally: python sort_colors_brute.py
if __name__ == "__main__":
    example1 = [2, 0, 2, 1, 1, 0]
    sortColors(example1)
    print(example1)
    example2 = [2, 0, 1]
    sortColors(example2)
    print(example2)
