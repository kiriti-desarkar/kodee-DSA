import json


# merge: both lists end up in nums1, sorted
def merge(nums1, m, nums2, n):
    # take the numbers of the second list, one by one
    for second in range(n):
        number = nums2[second]
        # start at the next empty seat
        seat = m + second
        # slide every bigger number one seat right
        while seat > 0 and nums1[seat - 1] > number:
            nums1[seat] = nums1[seat - 1]
            seat -= 1
        # now the number goes in
        nums1[seat] = number


if __name__ == "__main__":
    arg0 = [1, 2, 3, 0, 0, 0]; arg1 = 3; arg2 = [2, 5, 6]; arg3 = 3; merge(arg0, arg1, arg2, arg3); print(json.dumps(arg0).replace(',', ', '))
    arg0 = [1]; arg1 = 1; arg2 = []; arg3 = 0; merge(arg0, arg1, arg2, arg3); print(json.dumps(arg0).replace(',', ', '))
    arg0 = [0]; arg1 = 0; arg2 = [1]; arg3 = 1; merge(arg0, arg1, arg2, arg3); print(json.dumps(arg0).replace(',', ', '))
    arg0 = [2, 5, 9, 12, 0, 0, 0]; arg1 = 4; arg2 = [1, 7, 8]; arg3 = 3; merge(arg0, arg1, arg2, arg3); print(json.dumps(arg0).replace(',', ', '))
    arg0 = [2, 5, 9, 0, 0]; arg1 = 3; arg2 = [1, 7]; arg3 = 2; merge(arg0, arg1, arg2, arg3); print(json.dumps(arg0).replace(',', ', '))
    arg0 = [-4, 0, 0, 0]; arg1 = 2; arg2 = [0, 5]; arg3 = 2; merge(arg0, arg1, arg2, arg3); print(json.dumps(arg0).replace(',', ', '))
    arg0 = [0, 0]; arg1 = 0; arg2 = [3, 6]; arg3 = 2; merge(arg0, arg1, arg2, arg3); print(json.dumps(arg0).replace(',', ', '))
