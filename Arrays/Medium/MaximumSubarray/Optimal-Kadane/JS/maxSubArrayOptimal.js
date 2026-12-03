// maxSubArray: Kadane's, one running total, one pass
function maxSubArray(nums) {
    // best starts at the first number, never 0
    let best = nums[0];
    let total = 0;
    for (const num of nums) {
        total += num;
        if (total > best) best = total;
        // a negative total only hurts what comes next
        if (total < 0) total = 0;
    }
    return best;
}

// Run it locally: node maxSubArrayOptimal.js
console.log(maxSubArray([-2, 1, -3, 4, -1, 2, 1, -5, 4]));
console.log(maxSubArray([1]));
console.log(maxSubArray([5, 4, -1, 7, 8]));
console.log(maxSubArray([-4, -2, -7, -1, -5, -3]));
