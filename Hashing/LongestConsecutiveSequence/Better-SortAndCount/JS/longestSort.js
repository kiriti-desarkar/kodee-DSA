// length of the longest streak
function longestConsecutive(nums) {
    // sort: the streaks now stand side by side
    nums.sort((a, b) => a - b);
    let longest = 0;
    let length = 0;
    // go over the sorted list
    for (let spot = 0; spot < nums.length; spot++) {
        // look at the one before: a repeat changes nothing
        if (spot === 0 || nums[spot] > nums[spot - 1] + 1) {
            // a gap: start again
            length = 1;
        } else if (nums[spot] === nums[spot - 1] + 1) {
            length++;
        }
        // keep the longest
        longest = Math.max(longest, length);
    }
    return longest;
}

console.log(JSON.stringify(longestConsecutive([100, 4, 200, 1, 3, 2])).replace(/,/g, ', '));
console.log(JSON.stringify(longestConsecutive([0, 3, 7, 2, 5, 8, 4, 6, 0, 1])).replace(/,/g, ', '));
console.log(JSON.stringify(longestConsecutive([1, 0, 1, 2])).replace(/,/g, ', '));
console.log(JSON.stringify(longestConsecutive([12, 5, 3, 20, 6, 4, 13, 5])).replace(/,/g, ', '));
console.log(JSON.stringify(longestConsecutive([3, 3, 3, 4, 5, 6])).replace(/,/g, ', '));
console.log(JSON.stringify(longestConsecutive([0, -2, 1, -1, 3])).replace(/,/g, ', '));
console.log(JSON.stringify(longestConsecutive([])).replace(/,/g, ', '));
