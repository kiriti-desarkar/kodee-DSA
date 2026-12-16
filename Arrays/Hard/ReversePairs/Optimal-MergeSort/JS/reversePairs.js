// reversePairs: count the pairs where the first is more than double the second
function reversePairs(nums) {
    return sortCount(nums, 0, nums.length - 1);
}

// sort left to right, and count its pairs
function sortCount(nums, left, right) {
    // one number has no pairs
    if (left >= right) {
        return 0;
    }
    // ask each half the same question
    const mid = left + Math.floor((right - left) / 2);
    let pairs = sortCount(nums, left, mid);
    pairs += sortCount(nums, mid + 1, right);
    // first count across, then merge
    pairs += countAcross(nums, left, mid, right);
    mergeHalves(nums, left, mid, right);
    return pairs;
}

// count only: nothing moves
function countAcross(nums, left, mid, right) {
    let pairs = 0;
    let rightSpot = mid + 1;
    for (let leftSpot = left; leftSpot <= mid; leftSpot++) {
        // walk while the left number is more than double
        while (rightSpot <= right && nums[leftSpot] > 2 * nums[rightSpot]) {
            rightSpot++;
        }
        // everyone the finger passed is a pair
        pairs += rightSpot - (mid + 1);
    }
    return pairs;
}

// merge two sorted halves, no counting
function mergeHalves(nums, left, mid, right) {
    const merged = [];
    let leftSpot = left;
    let rightSpot = mid + 1;
    for (let spot = left; spot <= right; spot++) {
        // the smaller front goes first
        if (rightSpot > right || (leftSpot <= mid && nums[leftSpot] <= nums[rightSpot])) {
            merged.push(nums[leftSpot]);
            leftSpot++;
        } else {
            merged.push(nums[rightSpot]);
            rightSpot++;
        }
    }
    // put the sorted numbers back
    for (let copy = 0; copy < merged.length; copy++) {
        nums[left + copy] = merged[copy];
    }
}

console.log(JSON.stringify(reversePairs([1, 3, 2, 3, 1])).replace(/,/g, ', '));
console.log(JSON.stringify(reversePairs([2, 4, 3, 5, 1])).replace(/,/g, ', '));
console.log(JSON.stringify(reversePairs([7, 3, 8, 2, 6, 1])).replace(/,/g, ', '));
console.log(JSON.stringify(reversePairs([9, 4, 5, 2, 8, 3])).replace(/,/g, ', '));
console.log(JSON.stringify(reversePairs([11, 10, 9, 8, 7, 6])).replace(/,/g, ', '));
console.log(JSON.stringify(reversePairs([-5, -5, -5, -5, -5, -5])).replace(/,/g, ', '));
console.log(JSON.stringify(reversePairs([2147483647, 2147483647])).replace(/,/g, ', '));
console.log(JSON.stringify(reversePairs([1])).replace(/,/g, ', '));
