class Solution {
    // sortColors: just Merge Sort
    public void sortColors(int[] nums) {
        mergeSort(nums);
    }

    // slice and merge the whole range
    static void mergeSort(int[] nums) {
        int start = 0;
        int end = nums.length - 1;
        sliceMerge(nums, start, end);
    }

    static void sliceMerge(int[] nums, int start, int end) {
        // slice till one number is left
        if (start >= end) {
            return;
        }
        // find the middle
        int middle = start + (end - start) / 2;
        // slice left, slice right
        sliceMerge(nums, start, middle);
        sliceMerge(nums, middle + 1, end);
        // merge the two sorted halves
        merge(nums, start, middle, end);
    }

    // merge: temp pile, a finger on each half
    static void merge(int[] nums, int start, int middle, int end) {
        int[] temp = new int[end - start + 1];
        int left = start;
        int right = middle + 1;
        int spot = 0;
        // copy the smaller front into temp
        while (left <= middle && right <= end) {
            if (nums[left] <= nums[right]) {
                temp[spot] = nums[left];
                left++;
            } else {
                temp[spot] = nums[right];
                right++;
            }
            spot++;
        }
        // copy the leftovers
        while (left <= middle) {
            temp[spot] = nums[left];
            left++;
            spot++;
        }
        while (right <= end) {
            temp[spot] = nums[right];
            right++;
            spot++;
        }
        // copy temp back into nums, from start
        for (int copy = 0; copy < temp.length; copy++) {
            nums[start + copy] = temp[copy];
        }
    }
}

// Run it locally: javac SortColorsBrute.java && java Main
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
