// findErrorNums: the repeating number and the missing number
function findErrorNums(nums) {
    // what 1 to n should add up to
    const n = nums.length;
    const expectedSum = n * (n + 1) / 2;
    const expectedSquares = n * (n + 1) * (2 * n + 1) / 6;
    // what nums really adds up to
    let actualSum = 0;
    let actualSquares = 0;
    for (const num of nums) {
        actualSum += num;
        actualSquares += num * num;
    }
    // two equations: repeating - missing, then repeating + missing
    const diff = actualSum - expectedSum;
    const total = (actualSquares - expectedSquares) / diff;
    // solve them
    const repeating = (total + diff) / 2;
    const missing = (total - diff) / 2;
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
