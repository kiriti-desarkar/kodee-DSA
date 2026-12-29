// no negative numbers in this version
function longestSubarray(arr, k) {
    let start = 0;
    let total = 0;
    let longest = 0;
    for (let end = 0; end < arr.length; end++) {
        total += arr[end];
        // too much? drop from the left
        while (total > k && start <= end) {
            total -= arr[start];
            start++;
        }
        if (total === k) {
            longest = Math.max(longest, end - start + 1);
        }
    }
    return longest;
}

console.log(JSON.stringify(longestSubarray([4, 1, 2, 6, 3, 1, 5], 10)).replace(/,/g, ', '));
console.log(JSON.stringify(longestSubarray([12, 4, 6], 10)).replace(/,/g, ', '));
console.log(JSON.stringify(longestSubarray([4, 4, 4], 10)).replace(/,/g, ', '));
console.log(JSON.stringify(longestSubarray([0, 0, 5, 0, 0], 5)).replace(/,/g, ', '));
console.log(JSON.stringify(longestSubarray([0, 0, 0], 0)).replace(/,/g, ', '));
