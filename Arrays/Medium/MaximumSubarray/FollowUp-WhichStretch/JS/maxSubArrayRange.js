// maxSubArrayRange: Kadane's + where the best stretch starts and ends
function maxSubArrayRange(nums) {
    let best = nums[0];
    let total = 0;
    // start = where the current stretch began
    let start = 0, bestStart = 0, bestEnd = 0;
    for (let end = 0; end < nums.length; end++) {
        total += nums[end];
        if (total > best) {
            best = total;
            bestStart = start;
            bestEnd = end;
        }
        // after a drop, the next stretch starts on the next number
        if (total < 0) {
            total = 0;
            start = end + 1;
        }
    }
    return [bestStart, bestEnd];
}

// Run it locally: node maxSubArrayRange.js
console.log(JSON.stringify(maxSubArrayRange([-2, 1, -3, 4, -1, 2, 1, -5, 4])));
console.log(JSON.stringify(maxSubArrayRange([1])));
console.log(JSON.stringify(maxSubArrayRange([5, 4, -1, 7, 8])));
console.log(JSON.stringify(maxSubArrayRange([-4, -2, -7, -1, -5, -3])));
