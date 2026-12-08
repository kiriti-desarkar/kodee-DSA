// majorityElement: every number that shows up more than n / 3 times
function majorityElement(nums) {
    // keep the ones above n / 3
    const limit = Math.floor(nums.length / 3);
    const result = [];
    // better: a map counts every number; add it as it passes the limit
    const copiesOf = new Map();
    for (const num of nums) {
        const copies = (copiesOf.get(num) ?? 0) + 1;
        copiesOf.set(num, copies);
        if (copies === limit + 1) {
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
