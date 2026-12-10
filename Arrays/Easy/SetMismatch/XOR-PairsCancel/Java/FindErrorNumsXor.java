import java.util.*;

public class FindErrorNumsXor {
    // findErrorNums: the repeating number and the missing number
    static int[] findErrorNums(int[] nums) {
        // xor 1 to n and every num: pairs cancel, repeating ^ missing is left
        int n = nums.length;
        int both = 0;
        for (int value = 1; value <= n; value++) {
            both ^= value;
        }
        for (int num : nums) {
            both ^= num;
        }
        // the lowest 1 bit of both: repeating and missing differ there
        int splitBit = both & -both;
        // xor each side of the split on its own: one of them per side
        int withBit = 0;
        int withoutBit = 0;
        for (int value = 1; value <= n; value++) {
            if ((value & splitBit) != 0) {
                withBit ^= value;
            } else {
                withoutBit ^= value;
            }
        }
        for (int num : nums) {
            if ((num & splitBit) != 0) {
                withBit ^= num;
            } else {
                withoutBit ^= num;
            }
        }
        // the one we find in nums is the repeat
        for (int num : nums) {
            if (num == withBit) {
                return new int[] {withBit, withoutBit};
            }
        }
        return new int[] {withoutBit, withBit};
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
