import json


# merge: both lists end up in nums1, sorted
def merge(nums1, m, nums2, n):
    # copy the real numbers of the first list
    helper = nums1[:m]
    # start at the first number of each list
    first = 0
    second = 0
    # and at the first seat
    seat = 0
    # until every seat is full
    while seat < m + n:
        # the smaller one takes the seat
        if second == n or (first < m and helper[first] < nums2[second]):
            nums1[seat] = helper[first]
            first += 1
        else:
            nums1[seat] = nums2[second]
            second += 1
        # next seat, one step right
        seat += 1


if __name__ == "__main__":
    arg0 = [1, 2, 3, 0, 0, 0]; arg1 = 3; arg2 = [2, 5, 6]; arg3 = 3; merge(arg0, arg1, arg2, arg3); print(json.dumps(arg0).replace(',', ', '))
    arg0 = [1]; arg1 = 1; arg2 = []; arg3 = 0; merge(arg0, arg1, arg2, arg3); print(json.dumps(arg0).replace(',', ', '))
    arg0 = [0]; arg1 = 0; arg2 = [1]; arg3 = 1; merge(arg0, arg1, arg2, arg3); print(json.dumps(arg0).replace(',', ', '))
    arg0 = [2, 5, 9, 12, 0, 0, 0]; arg1 = 4; arg2 = [1, 7, 8]; arg3 = 3; merge(arg0, arg1, arg2, arg3); print(json.dumps(arg0).replace(',', ', '))
    arg0 = [2, 5, 9, 0, 0]; arg1 = 3; arg2 = [1, 7]; arg3 = 2; merge(arg0, arg1, arg2, arg3); print(json.dumps(arg0).replace(',', ', '))
    arg0 = [-4, 0, 0, 0]; arg1 = 2; arg2 = [0, 5]; arg3 = 2; merge(arg0, arg1, arg2, arg3); print(json.dumps(arg0).replace(',', ', '))
    arg0 = [0, 0]; arg1 = 0; arg2 = [3, 6]; arg3 = 2; merge(arg0, arg1, arg2, arg3); print(json.dumps(arg0).replace(',', ', '))
