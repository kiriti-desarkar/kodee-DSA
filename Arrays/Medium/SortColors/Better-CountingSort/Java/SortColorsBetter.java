class Solution {
    // sortColors: count, then write back
    public void sortColors(int[] nums) {
        // count each value
        int count0 = 0;
        int count1 = 0;
        int count2 = 0;
        for (int scan = 0; scan < nums.length; scan++) {
            if (nums[scan] == 0) {
                count0++;
            } else if (nums[scan] == 1) {
                count1++;
            } else {
                count2++;
            }
        }
        // write count0 zeros from the front
        int write = 0;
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
}

// Run it locally: javac SortColorsBetter.java && java Main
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
