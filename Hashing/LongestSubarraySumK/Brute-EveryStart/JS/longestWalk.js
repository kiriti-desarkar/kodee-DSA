// try every start, walk to the end
function longestSubarray(arr, k) {
    let longest = 0;
    for (let start = 0; start < arr.length; start++) {
        let total = 0;
        for (let end = start; end < arr.length; end++) {
            total += arr[end];
            if (total === k) {
                longest = Math.max(longest, end - start + 1);
            }
        }
    }
    return longest;
}

console.log(JSON.stringify(longestSubarray([4, -2, 2, 6, 5, -1, 6], 10)).replace(/,/g, ', '));
console.log(JSON.stringify(longestSubarray([10, 5, 2, 7, 1, -10], 15)).replace(/,/g, ', '));
console.log(JSON.stringify(longestSubarray([-5, 8, -14, 2, 4, 12], -5)).replace(/,/g, ', '));
console.log(JSON.stringify(longestSubarray([10, -10, 20, 30], 5)).replace(/,/g, ', '));
console.log(JSON.stringify(longestSubarray([3, -3, 5], 0)).replace(/,/g, ', '));
console.log(JSON.stringify(longestSubarray([4, -1, 6, 2, 3], 10)).replace(/,/g, ', '));
