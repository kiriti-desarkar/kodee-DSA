import json


# maxProduct: the biggest product of neighbours in a row
def maxProduct(nums):
    # best = the biggest product so far
    best = nums[0]
    for first in range(len(nums)):
        for last in range(first, len(nums)):
            # multiply the whole run again
            product = 1
            for spot in range(first, last + 1):
                product *= nums[spot]
            # a new record? keep it
            best = max(best, product)
    return best


if __name__ == "__main__":
    print(json.dumps(maxProduct([2, 3, -2, 4])).replace(',', ', '))
    print(json.dumps(maxProduct([-2, 0, -1])).replace(',', ', '))
    print(json.dumps(maxProduct([4, 2, -3, 5, 1, 3])).replace(',', ', '))
    print(json.dumps(maxProduct([-5])).replace(',', ', '))
    print(json.dumps(maxProduct([3, -2, 4, -1, 2])).replace(',', ', '))
    print(json.dumps(maxProduct([2, 3, -2, 4, -1, 0, 5])).replace(',', ', '))
    print(json.dumps(maxProduct([2, -1, -3, 4, -3, 0, 5])).replace(',', ', '))
    print(json.dumps(maxProduct([-1, -2, -3])).replace(',', ', '))
    print(json.dumps(maxProduct([0, -3])).replace(',', ', '))
