import java.util.*;

public class ReversePairsBrute {
    // reversePairs: count the pairs where the first is more than double the second
    static int reversePairs(int[] nums) {
        // brute: check every pair
        int pairs = 0;
        for (int first = 0; first < nums.length; first++) {
            for (int second = first + 1; second < nums.length; second++) {
                if (nums[first] > 2L * nums[second]) {
                    pairs++;
                }
            }
        }
        return pairs;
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
