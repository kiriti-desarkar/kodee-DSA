// maxProduct: the biggest product of neighbours in a row
function maxProduct(nums) {
    // best = the biggest product so far
    let best = nums[0];
    // biggest and smallest product ending here
    let biggest = nums[0];
    let smallest = nums[0];
    for (let spot = 1; spot < nums.length; spot++) {
        const number = nums[spot];
        // multiply both first, then change them
        const timesBiggest = biggest * number;
        const timesSmallest = smallest * number;
        // three choices: alone, times biggest, times smallest
        biggest = Math.max(number, timesBiggest, timesSmallest);
        smallest = Math.min(number, timesBiggest, timesSmallest);
        // a new record? keep it
        best = Math.max(best, biggest);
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
