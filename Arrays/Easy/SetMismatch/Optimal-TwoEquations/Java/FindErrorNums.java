import java.util.*;

public class FindErrorNums {
    // findErrorNums: the repeating number and the missing number
    static int[] findErrorNums(int[] nums) {
        // what 1 to n should add up to (long: the squares get big)
        long n = nums.length;
        long expectedSum = n * (n + 1) / 2;
        long expectedSquares = n * (n + 1) * (2 * n + 1) / 6;
        // what nums really adds up to
        long actualSum = 0;
        long actualSquares = 0;
        for (int num : nums) {
            actualSum += num;
            actualSquares += num * num;
        }
        // two equations: repeating - missing, then repeating + missing
        long diff = actualSum - expectedSum;
        long total = (actualSquares - expectedSquares) / diff;
        // solve them
        int repeating = (int) ((total + diff) / 2);
        int missing = (int) ((total - diff) / 2);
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
