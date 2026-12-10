// findErrorNums: the repeating number and the missing number
function findErrorNums(nums) {
    // xor 1 to n and every num: pairs cancel, repeating ^ missing is left
    const n = nums.length;
    let both = 0;
    for (let value = 1; value <= n; value++) {
        both ^= value;
    }
    for (const num of nums) {
        both ^= num;
    }
    // the lowest 1 bit of both: repeating and missing differ there
    const splitBit = both & -both;
    // xor each side of the split on its own: one of them per side
    let withBit = 0;
    let withoutBit = 0;
    for (let value = 1; value <= n; value++) {
        if ((value & splitBit) != 0) {
            withBit ^= value;
        } else {
            withoutBit ^= value;
        }
    }
    for (const num of nums) {
        if ((num & splitBit) != 0) {
            withBit ^= num;
        } else {
            withoutBit ^= num;
        }
    }
    // the one we find in nums is the repeat
    for (const num of nums) {
        if (num === withBit) {
            return [withBit, withoutBit];
        }
    }
    return [withoutBit, withBit];
}

console.log(JSON.stringify(findErrorNums([1, 2, 2, 4])).replace(/,/g, ', '));
console.log(JSON.stringify(findErrorNums([1, 1])).replace(/,/g, ', '));
console.log(JSON.stringify(findErrorNums([3, 1, 2, 5, 3, 6])).replace(/,/g, ', '));
console.log(JSON.stringify(findErrorNums([5, 2, 7, 8, 1, 3, 2, 6])).replace(/,/g, ', '));
console.log(JSON.stringify(findErrorNums([1, 3, 3])).replace(/,/g, ', '));
console.log(JSON.stringify(findErrorNums([2, 2])).replace(/,/g, ', '));
console.log(JSON.stringify(findErrorNums([3, 2, 2])).replace(/,/g, ', '));
console.log(JSON.stringify(findErrorNums([1, 5, 3, 2, 2])).replace(/,/g, ', '));
