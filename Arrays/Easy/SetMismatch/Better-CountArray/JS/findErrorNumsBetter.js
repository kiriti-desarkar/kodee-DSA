// findErrorNums: the repeating number and the missing number
function findErrorNums(nums) {
    // better: count every number in a slot of its own
    const n = nums.length;
    const copiesOf = new Array(n + 1).fill(0);
    for (const num of nums) {
        copiesOf[num]++;
    }
    // two copies: the repeat; zero copies: the missing one
    let repeating = 0;
    let missing = 0;
    for (let value = 1; value <= n; value++) {
        if (copiesOf[value] === 2) {
            repeating = value;
        } else if (copiesOf[value] === 0) {
            missing = value;
        }
    }
    return [repeating, missing];
}

console.log(JSON.stringify(findErrorNums([1, 2, 2, 4])).replace(/,/g, ', '));
console.log(JSON.stringify(findErrorNums([1, 1])).replace(/,/g, ', '));
console.log(JSON.stringify(findErrorNums([3, 1, 2, 5, 3, 6])).replace(/,/g, ', '));
console.log(JSON.stringify(findErrorNums([5, 2, 7, 8, 1, 3, 2, 6])).replace(/,/g, ', '));
console.log(JSON.stringify(findErrorNums([1, 3, 3])).replace(/,/g, ', '));
console.log(JSON.stringify(findErrorNums([2, 2])).replace(/,/g, ', '));
console.log(JSON.stringify(findErrorNums([3, 2, 2])).replace(/,/g, ', '));
console.log(JSON.stringify(findErrorNums([1, 5, 3, 2, 2])).replace(/,/g, ', '));
