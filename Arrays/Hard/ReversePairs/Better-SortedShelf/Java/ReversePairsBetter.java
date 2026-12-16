import java.util.*;

public class ReversePairsBetter {
    // reversePairs: count the pairs where the first is more than double the second
    static int reversePairs(int[] nums) {
        // better: everyone before me waits on a sorted shelf
        int[] shelf = new int[nums.length];
        int pairs = 0;
        for (int size = 0; size < nums.length; size++) {
            int number = nums[size];
            // everyone above double is a pair
            pairs += size - firstAbove(shelf, size, 2L * number);
            // slide the bigger ones right
            int spot = size;
            while (spot > 0 && shelf[spot - 1] > number) {
                shelf[spot] = shelf[spot - 1];
                spot--;
            }
            shelf[spot] = number;
        }
        return pairs;
    }

    // binary search: the first spot above the limit
    static int firstAbove(int[] shelf, int size, long limit) {
        int low = 0;
        int high = size;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (shelf[middle] > limit) {
                high = middle;
            } else {
                low = middle + 1;
            }
        }
        return low;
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
