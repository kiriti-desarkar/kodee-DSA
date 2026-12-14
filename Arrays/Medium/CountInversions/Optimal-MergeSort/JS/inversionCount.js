// inversionCount: count the pairs that are out of order
function inversionCount(arr) {
    return sortCount(arr, 0, arr.length - 1);
}

// sort left to right, and count its pairs
function sortCount(arr, left, right) {
    // one number has no pairs
    if (left >= right) {
        return 0;
    }
    // ask each half the same question
    const mid = left + Math.floor((right - left) / 2);
    let pairs = sortCount(arr, left, mid);
    pairs += sortCount(arr, mid + 1, right);
    // then count across the two sorted halves
    pairs += mergeCount(arr, left, mid, right);
    return pairs;
}

// merge two sorted halves, counting across them
function mergeCount(arr, left, mid, right) {
    const merged = [];
    let leftSpot = left;
    let rightSpot = mid + 1;
    let pairs = 0;
    // the smaller front goes first
    while (leftSpot <= mid && rightSpot <= right) {
        if (arr[leftSpot] <= arr[rightSpot]) {
            merged.push(arr[leftSpot]);
            leftSpot++;
        } else {
            // every left number still waiting is bigger
            pairs += mid - leftSpot + 1;
            merged.push(arr[rightSpot]);
            rightSpot++;
        }
    }
    // copy the leftovers
    while (leftSpot <= mid) {
        merged.push(arr[leftSpot]);
        leftSpot++;
    }
    while (rightSpot <= right) {
        merged.push(arr[rightSpot]);
        rightSpot++;
    }
    // put the sorted numbers back
    for (let copy = 0; copy < merged.length; copy++) {
        arr[left + copy] = merged[copy];
    }
    return pairs;
}

console.log(JSON.stringify(inversionCount([2, 4, 1, 3, 5])).replace(/,/g, ', '));
console.log(JSON.stringify(inversionCount([2, 3, 4, 5, 6])).replace(/,/g, ', '));
console.log(JSON.stringify(inversionCount([10, 10, 10])).replace(/,/g, ', '));
console.log(JSON.stringify(inversionCount([7, 3, 8, 2, 6, 1])).replace(/,/g, ', '));
console.log(JSON.stringify(inversionCount([2, 6, 4, 9, 4, 7])).replace(/,/g, ', '));
console.log(JSON.stringify(inversionCount([6, 5, 4, 3, 2, 1])).replace(/,/g, ', '));
console.log(JSON.stringify(inversionCount([1])).replace(/,/g, ', '));
