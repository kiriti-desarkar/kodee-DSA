// sortColors: three pointers, one pass
function sortColors(nums) {
    // low = next 0 spot, high = next 2 spot, mid reads
    let low = 0;
    let mid = 0;
    let high = nums.length - 1;
    // until the unchecked zone is empty
    while (mid <= high) {
        if (nums[mid] === 0) {
            // a 0: swap it to low, both move on
            const temp = nums[low];
            nums[low] = nums[mid];
            nums[mid] = temp;
            low++;
            mid++;
        } else if (nums[mid] === 1) {
            // a 1: already in the middle, move on
            mid++;
        } else {
            // a 2: swap it to high, mid checks the new card
            const temp = nums[mid];
            nums[mid] = nums[high];
            nums[high] = temp;
            high--;
        }
    }
}

// Run it locally: node sortColorsOptimal.js
const example1 = [2, 0, 2, 1, 1, 0];
sortColors(example1);
console.log(JSON.stringify(example1));
const example2 = [2, 0, 1];
sortColors(example2);
console.log(JSON.stringify(example2));
