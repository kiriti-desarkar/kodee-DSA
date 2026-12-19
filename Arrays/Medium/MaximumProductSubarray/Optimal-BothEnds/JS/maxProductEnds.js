// maxProduct: the biggest product of neighbours in a row
function maxProduct(nums) {
    // best = the biggest product so far
    let best = nums[0];
    // one product from the left, one from the right
    let fromLeft = 1;
    let fromRight = 1;
    for (let spot = 0; spot < nums.length; spot++) {
        // multiply from both ends
        fromLeft *= nums[spot];
        fromRight *= nums[nums.length - 1 - spot];
        // a new record? keep it
        best = Math.max(best, fromLeft, fromRight);
        // after a zero, start again from one
        if (fromLeft === 0) {
            fromLeft = 1;
        }
        if (fromRight === 0) {
            fromRight = 1;
        }
    }
    return best + 0;
}

console.log(JSON.stringify(maxProduct([2, 3, -2, 4])).replace(/,/g, ', '));
console.log(JSON.stringify(maxProduct([-2, 0, -1])).replace(/,/g, ', '));
console.log(JSON.stringify(maxProduct([4, 2, -3, 5, 1, 3])).replace(/,/g, ', '));
console.log(JSON.stringify(maxProduct([-5])).replace(/,/g, ', '));
console.log(JSON.stringify(maxProduct([3, -2, 4, -1, 2])).replace(/,/g, ', '));
console.log(JSON.stringify(maxProduct([2, 3, -2, 4, -1, 0, 5])).replace(/,/g, ', '));
console.log(JSON.stringify(maxProduct([2, -1, -3, 4, -3, 0, 5])).replace(/,/g, ', '));
console.log(JSON.stringify(maxProduct([-1, -2, -3])).replace(/,/g, ', '));
console.log(JSON.stringify(maxProduct([0, -3])).replace(/,/g, ', '));
