import java.util.*;

public class MaxProductEnds {
    // maxProduct: the biggest product of neighbours in a row
    static int maxProduct(int[] nums) {
        // best = the biggest product so far
        int best = nums[0];
        // one product from the left, one from the right
        int fromLeft = 1;
        int fromRight = 1;
        for (int spot = 0; spot < nums.length; spot++) {
            // multiply from both ends
            fromLeft *= nums[spot];
            fromRight *= nums[nums.length - 1 - spot];
            // a new record? keep it
            best = Math.max(best, Math.max(fromLeft, fromRight));
            // after a zero, start again from one
            if (fromLeft == 0) {
                fromLeft = 1;
            }
            if (fromRight == 0) {
                fromRight = 1;
            }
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
