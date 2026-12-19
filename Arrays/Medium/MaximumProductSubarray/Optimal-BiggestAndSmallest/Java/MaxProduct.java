import java.util.*;

public class MaxProduct {
    // maxProduct: the biggest product of neighbours in a row
    static int maxProduct(int[] nums) {
        // best = the biggest product so far
        int best = nums[0];
        // biggest and smallest product ending here
        int biggest = nums[0];
        int smallest = nums[0];
        for (int spot = 1; spot < nums.length; spot++) {
            int number = nums[spot];
            // multiply both first, then change them
            int timesBiggest = biggest * number;
            int timesSmallest = smallest * number;
            // three choices: alone, times biggest, times smallest
            biggest = Math.max(number, Math.max(timesBiggest, timesSmallest));
            smallest = Math.min(number, Math.min(timesBiggest, timesSmallest));
            // a new record? keep it
            best = Math.max(best, biggest);
        }
        return best;
    }

    static String show(Object o) {
        if (o instanceof int[]) return java.util.Arrays.toString((int[]) o);
        if (o instanceof long[]) return java.util.Arrays.toString((long[]) o);
        if (o instanceof boolean[]) return java.util.Arrays.toString((boolean[]) o);
        if (o instanceof Object[]) return java.util.Arrays.deepToString((Object[]) o);
        return String.valueOf(o);
    }

    public static void main(String[] args) {
        System.out.println(show(maxProduct(new int[]{2, 3, -2, 4})));
        System.out.println(show(maxProduct(new int[]{-2, 0, -1})));
        System.out.println(show(maxProduct(new int[]{4, 2, -3, 5, 1, 3})));
        System.out.println(show(maxProduct(new int[]{-5})));
        System.out.println(show(maxProduct(new int[]{3, -2, 4, -1, 2})));
        System.out.println(show(maxProduct(new int[]{2, 3, -2, 4, -1, 0, 5})));
        System.out.println(show(maxProduct(new int[]{2, -1, -3, 4, -3, 0, 5})));
        System.out.println(show(maxProduct(new int[]{-1, -2, -3})));
        System.out.println(show(maxProduct(new int[]{0, -3})));
    }
}
