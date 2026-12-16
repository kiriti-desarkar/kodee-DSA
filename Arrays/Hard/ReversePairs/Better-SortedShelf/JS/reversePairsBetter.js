// reversePairs: count the pairs where the first is more than double the second
function reversePairs(nums) {
    // better: everyone before me waits on a sorted shelf
    const shelf = [];
    let pairs = 0;
    for (const number of nums) {
        // everyone above double is a pair
        pairs += shelf.length - firstAbove(shelf, 2 * number);
        // put the number in its place
        shelf.splice(firstAbove(shelf, number), 0, number);
    }
    return pairs;
}

// binary search: the first spot above the limit
function firstAbove(shelf, limit) {
    let low = 0;
    let high = shelf.length;
    while (low < high) {
        const middle = Math.floor((low + high) / 2);
        if (shelf[middle] > limit) {
            high = middle;
        } else {
            low = middle + 1;
        }
    }
    return low;
}

console.log(JSON.stringify(reversePairs([1, 3, 2, 3, 1])).replace(/,/g, ', '));
console.log(JSON.stringify(reversePairs([2, 4, 3, 5, 1])).replace(/,/g, ', '));
console.log(JSON.stringify(reversePairs([7, 3, 8, 2, 6, 1])).replace(/,/g, ', '));
console.log(JSON.stringify(reversePairs([9, 4, 5, 2, 8, 3])).replace(/,/g, ', '));
console.log(JSON.stringify(reversePairs([11, 10, 9, 8, 7, 6])).replace(/,/g, ', '));
console.log(JSON.stringify(reversePairs([-5, -5, -5, -5, -5, -5])).replace(/,/g, ', '));
console.log(JSON.stringify(reversePairs([2147483647, 2147483647])).replace(/,/g, ', '));
console.log(JSON.stringify(reversePairs([1])).replace(/,/g, ', '));
