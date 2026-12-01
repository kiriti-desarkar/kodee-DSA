// sortColors: just Merge Sort
function sortColors(nums) {
    mergeSort(nums);
}

// slice and merge the whole range
function mergeSort(nums) {
    const start = 0;
    const end = nums.length - 1;
    sliceMerge(nums, start, end);
}

function sliceMerge(nums, start, end) {
    // slice till one number is left
    if (start >= end) {
        return;
    }
    // find the middle
    const middle = start + Math.floor((end - start) / 2);
    // slice left, slice right
    sliceMerge(nums, start, middle);
    sliceMerge(nums, middle + 1, end);
    // merge the two sorted halves
    merge(nums, start, middle, end);
}

// merge: temp pile, a finger on each half
function merge(nums, start, middle, end) {
    const temp = [];
    let left = start;
    let right = middle + 1;
    // copy the smaller front into temp
    while (left <= middle && right <= end) {
        if (nums[left] <= nums[right]) {
            temp.push(nums[left]);
            left++;
        } else {
            temp.push(nums[right]);
            right++;
        }
    }
    // copy the leftovers
    while (left <= middle) {
        temp.push(nums[left]);
        left++;
    }
    while (right <= end) {
        temp.push(nums[right]);
        right++;
    }
    // copy temp back into nums, from start
    for (let copy = 0; copy < temp.length; copy++) {
        nums[start + copy] = temp[copy];
    }
}

// Run it locally: node sortColorsBrute.js
const example1 = [2, 0, 2, 1, 1, 0];
sortColors(example1);
console.log(JSON.stringify(example1));
const example2 = [2, 0, 1];
sortColors(example2);
console.log(JSON.stringify(example2));
