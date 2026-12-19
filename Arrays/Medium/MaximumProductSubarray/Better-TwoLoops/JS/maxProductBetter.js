// maxProduct: the biggest product of neighbours in a row
function maxProduct(nums) {
    // best = the biggest product so far
    let best = nums[0];
    for (let first = 0; first < nums.length; first++) {
        // keep the product while the run grows
        let product = 1;
        for (let last = first; last < nums.length; last++) {
            product *= nums[last];
            // a new record? keep it
            best = Math.max(best, product);
        }
    }
    return best;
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
