class Solution {
    // sortColors: three pointers, one pass
    public void sortColors(int[] nums) {
        // low = next 0 spot, high = next 2 spot, mid reads
        int low = 0;
        int mid = 0;
        int high = nums.length - 1;
        // until the unchecked zone is empty
        while (mid <= high) {
            if (nums[mid] == 0) {
                // a 0: swap it to low, both move on
                int temp = nums[low];
                nums[low] = nums[mid];
                nums[mid] = temp;
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                // a 1: already in the middle, move on
                mid++;
            } else {
                // a 2: swap it to high, mid checks the new card
                int temp = nums[mid];
                nums[mid] = nums[high];
                nums[high] = temp;
                high--;
            }
        }
    }
}

// Run it locally: javac SortColorsOptimal.java && java Main
class Main {
    public static void main(String[] args) {
        int[] example1 = {2, 0, 2, 1, 1, 0};
        new Solution().sortColors(example1);
        System.out.println(java.util.Arrays.toString(example1));
        int[] example2 = {2, 0, 1};
        new Solution().sortColors(example2);
        System.out.println(java.util.Arrays.toString(example2));
    }
}
