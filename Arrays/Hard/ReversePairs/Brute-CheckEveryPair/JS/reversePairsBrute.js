// reversePairs: count the pairs where the first is more than double the second
function reversePairs(nums) {
    // brute: check every pair
    let pairs = 0;
    for (let first = 0; first < nums.length; first++) {
        for (let second = first + 1; second < nums.length; second++) {
            if (nums[first] > 2 * nums[second]) {
                pairs++;
            }
        }
    }
    return pairs;
}

console.log(JSON.stringify(reversePairs([1, 3, 2, 3, 1])).replace(/,/g, ', '));
console.log(JSON.stringify(reversePairs([2, 4, 3, 5, 1])).replace(/,/g, ', '));
console.log(JSON.stringify(reversePairs([7, 3, 8, 2, 6, 1])).replace(/,/g, ', '));
console.log(JSON.stringify(reversePairs([9, 4, 5, 2, 8, 3])).replace(/,/g, ', '));
console.log(JSON.stringify(reversePairs([11, 10, 9, 8, 7, 6])).replace(/,/g, ', '));
console.log(JSON.stringify(reversePairs([-5, -5, -5, -5, -5, -5])).replace(/,/g, ', '));
console.log(JSON.stringify(reversePairs([2147483647, 2147483647])).replace(/,/g, ', '));
console.log(JSON.stringify(reversePairs([1])).replace(/,/g, ', '));
