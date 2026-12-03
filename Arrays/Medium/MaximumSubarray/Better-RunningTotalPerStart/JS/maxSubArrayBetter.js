// maxSubArray: a running total for every start
function maxSubArray(nums) {
    let best = nums[0];
    for (let start = 0; start < nums.length; start++) {
        // each start gets a fresh running total
        let total = 0;
        for (let end = start; end < nums.length; end++) {
            total += nums[end];
            if (total > best) best = total;
        }
    }
    return best;
}

// Run it locally: node maxSubArrayBetter.js
console.log(maxSubArray([-2, 1, -3, 4, -1, 2, 1, -5, 4]));
console.log(maxSubArray([1]));
console.log(maxSubArray([5, 4, -1, 7, 8]));
console.log(maxSubArray([-4, -2, -7, -1, -5, -3]));
