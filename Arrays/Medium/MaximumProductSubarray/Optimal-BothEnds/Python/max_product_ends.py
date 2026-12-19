import json


# maxProduct: the biggest product of neighbours in a row
def maxProduct(nums):
    # best = the biggest product so far
    best = nums[0]
    # one product from the left, one from the right
    fromLeft = 1
    fromRight = 1
    for spot in range(len(nums)):
        # multiply from both ends
        fromLeft *= nums[spot]
        fromRight *= nums[len(nums) - 1 - spot]
        # a new record? keep it
        best = max(best, fromLeft, fromRight)
        # after a zero, start again from one
        if fromLeft == 0:
            fromLeft = 1
        if fromRight == 0:
            fromRight = 1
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
