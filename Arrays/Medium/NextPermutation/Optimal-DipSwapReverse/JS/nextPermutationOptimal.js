// nextPermutation: the next bigger arrangement, in place
function nextPermutation(nums) {
    // pivot = from the right, the first number smaller than its right neighbour
    let pivot = nums.length - 2;
    while (pivot >= 0 && nums[pivot] >= nums[pivot + 1]) {
        pivot--;
    }
    // a pivot? swap it with the first bigger number from the right
    if (pivot >= 0) {
        let swapWith = nums.length - 1;
        while (nums[swapWith] <= nums[pivot]) {
            swapWith--;
        }
        [nums[pivot], nums[swapWith]] = [nums[swapWith], nums[pivot]];
    }
    // the tail is still falling: reverse it, smallest first
    let left = pivot + 1;
    let right = nums.length - 1;
    while (left < right) {
        [nums[left], nums[right]] = [nums[right], nums[left]];
        left++;
        right--;
    }
}

// Run it locally: node nextPermutationOptimal.js
function run(nums) {
    nextPermutation(nums);
    console.log(nums.join(" "));
}
run([1, 2, 3]);
run([3, 2, 1]);
run([1, 1, 5]);
run([2, 4, 5, 3, 1]);
