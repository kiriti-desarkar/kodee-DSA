// nextPermutation: the next bigger arrangement, in place
function nextPermutation(nums) {
    // brute: every arrangement in a list, sorted smallest first
    const rows = [];
    buildRows([...nums], 0, rows);
    rows.sort(compareRows);
    // answer = the first row bigger than ours, else wrap to the smallest
    let answer = rows[0];
    for (const row of rows) {
        if (compareRows(row, nums) > 0) {
            answer = row;
            break;
        }
    }
    // copy the answer into nums
    for (let place = 0; place < nums.length; place++) {
        nums[place] = answer[place];
    }
}
// buildRows: every number takes a turn in this place
function buildRows(digits, place, rows) {
    if (place === digits.length) {
        rows.push([...digits]);
        return;
    }
    for (let pick = place; pick < digits.length; pick++) {
        [digits[place], digits[pick]] = [digits[pick], digits[place]];
        buildRows(digits, place + 1, rows);
        [digits[place], digits[pick]] = [digits[pick], digits[place]];
    }
}
// compareRows: the first different number decides
function compareRows(a, b) {
    for (let place = 0; place < a.length; place++) {
        if (a[place] !== b[place]) {
            return a[place] - b[place];
        }
    }
    return 0;
}

// Run it locally: node nextPermutationBrute.js
function run(nums) {
    nextPermutation(nums);
    console.log(nums.join(" "));
}
run([1, 2, 3]);
run([3, 2, 1]);
run([1, 1, 5]);
run([2, 4, 5, 3, 1]);
