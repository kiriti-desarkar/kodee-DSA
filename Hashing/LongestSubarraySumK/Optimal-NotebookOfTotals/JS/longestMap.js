// longest stretch that adds up to k
function longestSubarray(arr, k) {
    // total -> the first place we saw it
    const firstSeen = new Map();
    // a total of 0, before the first number
    firstSeen.set(0, -1);
    let total = 0;
    let longest = 0;
    for (let end = 0; end < arr.length; end++) {
        total += arr[end];
        // was the total k lower before?
        if (firstSeen.has(total - k)) {
            longest = Math.max(longest, end - firstSeen.get(total - k));
        }
        // keep only the first place
        if (!firstSeen.has(total)) {
            firstSeen.set(total, end);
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
