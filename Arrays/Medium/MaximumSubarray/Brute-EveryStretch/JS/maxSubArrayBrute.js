// maxSubArray: every stretch, added from scratch
function maxSubArray(nums) {
    let best = nums[0];
    for (let start = 0; start < nums.length; start++) {
        for (let end = start; end < nums.length; end++) {
            // add the stretch start..end from scratch
            let total = 0;
            for (let cell = start; cell <= end; cell++) total += nums[cell];
            if (total > best) best = total;
        }
    }
    return best;
}

// Run it locally: node maxSubArrayBrute.js
console.log(maxSubArray([-2, 1, -3, 4, -1, 2, 1, -5, 4]));
console.log(maxSubArray([1]));
console.log(maxSubArray([5, 4, -1, 7, 8]));
console.log(maxSubArray([-4, -2, -7, -1, -5, -3]));
