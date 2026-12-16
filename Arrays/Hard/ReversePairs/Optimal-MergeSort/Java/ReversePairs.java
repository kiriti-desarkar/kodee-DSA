import java.util.*;

public class ReversePairs {
    // reversePairs: count the pairs where the first is more than double the second
    static int reversePairs(int[] nums) {
        return sortCount(nums, 0, nums.length - 1);
    }

    // sort left to right, and count its pairs
    static int sortCount(int[] nums, int left, int right) {
        // one number has no pairs
        if (left >= right) {
            return 0;
        }
        // ask each half the same question
        int mid = left + (right - left) / 2;
        int pairs = sortCount(nums, left, mid);
        pairs += sortCount(nums, mid + 1, right);
        // first count across, then merge
        pairs += countAcross(nums, left, mid, right);
        mergeHalves(nums, left, mid, right);
        return pairs;
    }

    // count only: nothing moves
    static int countAcross(int[] nums, int left, int mid, int right) {
        int pairs = 0;
        int rightSpot = mid + 1;
        for (int leftSpot = left; leftSpot <= mid; leftSpot++) {
            // walk while the left number is more than double
            while (rightSpot <= right && nums[leftSpot] > 2L * nums[rightSpot]) {
                rightSpot++;
            }
            // everyone the finger passed is a pair
            pairs += rightSpot - (mid + 1);
        }
        return pairs;
    }

    // merge two sorted halves, no counting
    static void mergeHalves(int[] nums, int left, int mid, int right) {
        int[] merged = new int[right - left + 1];
        int leftSpot = left;
        int rightSpot = mid + 1;
        for (int spot = 0; spot < merged.length; spot++) {
            // the smaller front goes first
            if (rightSpot > right || (leftSpot <= mid && nums[leftSpot] <= nums[rightSpot])) {
                merged[spot] = nums[leftSpot];
                leftSpot++;
            } else {
                merged[spot] = nums[rightSpot];
                rightSpot++;
            }
        }
        // put the sorted numbers back
        for (int copy = 0; copy < merged.length; copy++) {
            nums[left + copy] = merged[copy];
        }
    }

    static String show(Object o) {
        if (o instanceof int[]) return java.util.Arrays.toString((int[]) o);
        if (o instanceof long[]) return java.util.Arrays.toString((long[]) o);
        if (o instanceof boolean[]) return java.util.Arrays.toString((boolean[]) o);
        if (o instanceof Object[]) return java.util.Arrays.deepToString((Object[]) o);
        return String.valueOf(o);
    }

    public static void main(String[] args) {
        System.out.println(show(reversePairs(new int[]{1, 3, 2, 3, 1})));
        System.out.println(show(reversePairs(new int[]{2, 4, 3, 5, 1})));
        System.out.println(show(reversePairs(new int[]{7, 3, 8, 2, 6, 1})));
        System.out.println(show(reversePairs(new int[]{9, 4, 5, 2, 8, 3})));
        System.out.println(show(reversePairs(new int[]{11, 10, 9, 8, 7, 6})));
        System.out.println(show(reversePairs(new int[]{-5, -5, -5, -5, -5, -5})));
        System.out.println(show(reversePairs(new int[]{2147483647, 2147483647})));
        System.out.println(show(reversePairs(new int[]{1})));
    }
}
