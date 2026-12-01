# sortColors: count, then write back
def sortColors(nums):
    # count each value
    count0 = 0
    count1 = 0
    count2 = 0
    for scan in range(len(nums)):
        if nums[scan] == 0:
            count0 += 1
        elif nums[scan] == 1:
            count1 += 1
        else:
            count2 += 1
    # write count0 zeros from the front
    write = 0
    while count0 > 0:
        nums[write] = 0
        write += 1
        count0 -= 1
    # then count1 ones
    while count1 > 0:
        nums[write] = 1
        write += 1
        count1 -= 1
    # then count2 twos
    while count2 > 0:
        nums[write] = 2
        write += 1
        count2 -= 1


# Run it locally: python sort_colors_better.py
if __name__ == "__main__":
    example1 = [2, 0, 2, 1, 1, 0]
    sortColors(example1)
    print(example1)
    example2 = [2, 0, 1]
    sortColors(example2)
    print(example2)
