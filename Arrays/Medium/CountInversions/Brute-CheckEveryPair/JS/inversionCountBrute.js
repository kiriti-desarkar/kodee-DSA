// inversionCount: count the pairs that are out of order
function inversionCount(arr) {
    // brute: check every pair
    let pairs = 0;
    for (let first = 0; first < arr.length; first++) {
        for (let second = first + 1; second < arr.length; second++) {
            if (arr[first] > arr[second]) {
                pairs++;
            }
        }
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
