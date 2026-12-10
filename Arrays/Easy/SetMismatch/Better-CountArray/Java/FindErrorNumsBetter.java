import java.util.*;

public class FindErrorNumsBetter {
    // findErrorNums: the repeating number and the missing number
    static int[] findErrorNums(int[] nums) {
        // better: count every number in a slot of its own
        int n = nums.length;
        int[] copiesOf = new int[n + 1];
        for (int num : nums) {
            copiesOf[num]++;
        }
        // two copies: the repeat; zero copies: the missing one
        int repeating = 0;
        int missing = 0;
        for (int value = 1; value <= n; value++) {
            if (copiesOf[value] == 2) {
                repeating = value;
            } else if (copiesOf[value] == 0) {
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
