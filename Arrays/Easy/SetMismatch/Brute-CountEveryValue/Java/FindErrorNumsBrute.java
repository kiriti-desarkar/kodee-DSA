import java.util.*;

public class FindErrorNumsBrute {
    // findErrorNums: the repeating number and the missing number
    static int[] findErrorNums(int[] nums) {
        // brute: for every value, walk the whole list and count its copies
        int n = nums.length;
        // two copies: the repeat; zero copies: the missing one
        int repeating = 0;
        int missing = 0;
        for (int value = 1; value <= n; value++) {
            int copies = 0;
            for (int num : nums) {
                if (num == value) {
                    copies++;
                }
            }
            if (copies == 2) {
                repeating = value;
            } else if (copies == 0) {
                missing = value;
            }
        }
        return new int[] {repeating, missing};
    }

    static String show(Object o) {
        if (o instanceof int[]) return java.util.Arrays.toString((int[]) o);
        if (o instanceof long[]) return java.util.Arrays.toString((long[]) o);
        if (o instanceof boolean[]) return java.util.Arrays.toString((boolean[]) o);
        if (o instanceof Object[]) return java.util.Arrays.deepToString((Object[]) o);
        return String.valueOf(o);
    }

    public static void main(String[] args) {
        System.out.println(show(findErrorNums(new int[]{1, 2, 2, 4})));
        System.out.println(show(findErrorNums(new int[]{1, 1})));
        System.out.println(show(findErrorNums(new int[]{3, 1, 2, 5, 3, 6})));
        System.out.println(show(findErrorNums(new int[]{5, 2, 7, 8, 1, 3, 2, 6})));
        System.out.println(show(findErrorNums(new int[]{1, 3, 3})));
        System.out.println(show(findErrorNums(new int[]{2, 2})));
        System.out.println(show(findErrorNums(new int[]{3, 2, 2})));
        System.out.println(show(findErrorNums(new int[]{1, 5, 3, 2, 2})));
    }
}
