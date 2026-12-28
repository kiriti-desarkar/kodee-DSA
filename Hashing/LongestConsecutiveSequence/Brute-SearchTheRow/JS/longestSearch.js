// length of the longest streak
function longestConsecutive(nums) {
    let longest = 0;
    // start from every number in the list
    for (const number of nums) {
        // count to the right, searching the whole list
        let length = 1;
        while (nums.includes(number + length)) {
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
