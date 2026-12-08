// majorityElement: every number that shows up more than n / 3 times
function majorityElement(nums) {
    // keep the ones above n / 3
    const limit = Math.floor(nums.length / 3);
    const result = [];
    // brute: for each number, walk the whole list and count its copies
    for (const num of nums) {
        let copies = 0;
        for (const other of nums) {
            if (other === num) {
                copies++;
            }
        }
        // more than the limit, and not added yet? add it
        if (copies > limit && !result.includes(num)) {
            result.push(num);
        }
    }
    return result;
}

console.log(JSON.stringify(majorityElement([3, 2, 3])).replace(/,/g, ', '));
console.log(JSON.stringify(majorityElement([1])).replace(/,/g, ', '));
console.log(JSON.stringify(majorityElement([1, 2])).replace(/,/g, ', '));
console.log(JSON.stringify(majorityElement([1, 1, 1, 3, 3, 2, 2, 2])).replace(/,/g, ', '));
console.log(JSON.stringify(majorityElement([1, 1, 2, 2, 2])).replace(/,/g, ', '));
console.log(JSON.stringify(majorityElement([0, 0, 0])).replace(/,/g, ', '));
console.log(JSON.stringify(majorityElement([1, 2, 3, 1, 2, 3])).replace(/,/g, ', '));
console.log(JSON.stringify(majorityElement([1, 2, 3, 3, 3, 3])).replace(/,/g, ', '));
