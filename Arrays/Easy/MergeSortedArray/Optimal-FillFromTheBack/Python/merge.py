import json


# merge: both lists end up in nums1, sorted
def merge(nums1, m, nums2, n):
    # start at the last number of each list
    first = m - 1
    second = n - 1
    # and at the last empty seat
    seat = m + n - 1
    # while anyone in nums2 is waiting
    while second >= 0:
        # the bigger one takes the seat
        if first >= 0 and nums1[first] > nums2[second]:
            nums1[seat] = nums1[first]
            first -= 1
        else:
            nums1[seat] = nums2[second]
            second -= 1
        # next seat, one step left
        seat -= 1


if __name__ == "__main__":
    arg0 = [1, 2, 3, 0, 0, 0]; arg1 = 3; arg2 = [2, 5, 6]; arg3 = 3; merge(arg0, arg1, arg2, arg3); print(json.dumps(arg0).replace(',', ', '))
    arg0 = [1]; arg1 = 1; arg2 = []; arg3 = 0; merge(arg0, arg1, arg2, arg3); print(json.dumps(arg0).replace(',', ', '))
    arg0 = [0]; arg1 = 0; arg2 = [1]; arg3 = 1; merge(arg0, arg1, arg2, arg3); print(json.dumps(arg0).replace(',', ', '))
    arg0 = [2, 5, 9, 12, 0, 0, 0]; arg1 = 4; arg2 = [1, 7, 8]; arg3 = 3; merge(arg0, arg1, arg2, arg3); print(json.dumps(arg0).replace(',', ', '))
    arg0 = [2, 5, 9, 0, 0]; arg1 = 3; arg2 = [1, 7]; arg3 = 2; merge(arg0, arg1, arg2, arg3); print(json.dumps(arg0).replace(',', ', '))
    arg0 = [-4, 0, 0, 0]; arg1 = 2; arg2 = [0, 5]; arg3 = 2; merge(arg0, arg1, arg2, arg3); print(json.dumps(arg0).replace(',', ', '))
    arg0 = [0, 0]; arg1 = 0; arg2 = [3, 6]; arg3 = 2; merge(arg0, arg1, arg2, arg3); print(json.dumps(arg0).replace(',', ', '))
