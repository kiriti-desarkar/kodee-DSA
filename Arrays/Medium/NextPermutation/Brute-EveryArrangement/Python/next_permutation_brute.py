# nextPermutation: the next bigger arrangement, in place
def nextPermutation(nums):
    # brute: every arrangement in a list, sorted smallest first
    rows = []
    buildRows(nums[:], 0, rows)
    rows.sort()
    # answer = the first row bigger than ours, else wrap to the smallest
    answer = rows[0]
    for row in rows:
        if row > nums:
            answer = row
            break
    # copy the answer into nums
    nums[:] = answer
# buildRows: every number takes a turn in this place
def buildRows(digits, place, rows):
    if place == len(digits):
        rows.append(digits[:])
        return
    for pick in range(place, len(digits)):
        digits[place], digits[pick] = digits[pick], digits[place]
        buildRows(digits, place + 1, rows)
        digits[place], digits[pick] = digits[pick], digits[place]


# Run it locally: python next_permutation_brute.py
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
