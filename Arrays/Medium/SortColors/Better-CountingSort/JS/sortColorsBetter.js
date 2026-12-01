// sortColors: count, then write back
function sortColors(nums) {
    // count each value
    let count0 = 0;
    let count1 = 0;
    let count2 = 0;
    for (let scan = 0; scan < nums.length; scan++) {
        if (nums[scan] === 0) {
            count0++;
        } else if (nums[scan] === 1) {
            count1++;
        } else {
            count2++;
        }
    }
    // write count0 zeros from the front
    let write = 0;
    while (count0 > 0) {
        nums[write] = 0;
        write++;
        count0--;
    }
    // then count1 ones
    while (count1 > 0) {
        nums[write] = 1;
        write++;
        count1--;
    }
    // then count2 twos
    while (count2 > 0) {
        nums[write] = 2;
        write++;
        count2--;
    }
}

// Run it locally: node sortColorsBetter.js
const example1 = [2, 0, 2, 1, 1, 0];
sortColors(example1);
console.log(JSON.stringify(example1));
const example2 = [2, 0, 1];
sortColors(example2);
console.log(JSON.stringify(example2));
