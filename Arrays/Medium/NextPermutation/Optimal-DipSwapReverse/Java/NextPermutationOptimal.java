class Solution {
    // nextPermutation: the next bigger arrangement, in place
    public void nextPermutation(int[] nums) {
        // pivot = from the right, the first number smaller than its right neighbour
        int pivot = nums.length - 2;
        while (pivot >= 0 && nums[pivot] >= nums[pivot + 1]) {
            pivot--;
        }
        // a pivot? swap it with the first bigger number from the right
        if (pivot >= 0) {
            int swapWith = nums.length - 1;
            while (nums[swapWith] <= nums[pivot]) {
                swapWith--;
            }
            int held = nums[pivot];
            nums[pivot] = nums[swapWith];
            nums[swapWith] = held;
        }
        // the tail is still falling: reverse it, smallest first
        int left = pivot + 1;
        int right = nums.length - 1;
        while (left < right) {
            int held = nums[left];
            nums[left] = nums[right];
            nums[right] = held;
            left++;
            right--;
        }
    }
}

// Run it locally: javac NextPermutationOptimal.java && java Main
class Main {
    static void run(int[] nums) {
        new Solution().nextPermutation(nums);
        System.out.println(java.util.Arrays.toString(nums));
    }

    public static void main(String[] args) {
        run(new int[]{1, 2, 3});
        run(new int[]{3, 2, 1});
        run(new int[]{1, 1, 5});
        run(new int[]{2, 4, 5, 3, 1});
    }
}
