import java.util.*;

public class LongestSearch {
    // length of the longest streak
    static int longestConsecutive(int[] nums) {
        int longest = 0;
        // start from every number in the list
        for (int number : nums) {
            // count to the right
            int length = 1;
            boolean found = true;
            while (found) {
                found = false;
                // search the whole list for the next number
                for (int other : nums) {
                    if (other == number + length) {
                        found = true;
                        length++;
                        break;
                    }
                }
            }
            // keep the longest
            longest = Math.max(longest, length);
        }
        return longest;
    }

    static String show(Object o) {
        if (o instanceof int[]) return java.util.Arrays.toString((int[]) o);
        if (o instanceof long[]) return java.util.Arrays.toString((long[]) o);
        if (o instanceof boolean[]) return java.util.Arrays.toString((boolean[]) o);
        if (o instanceof Object[]) return java.util.Arrays.deepToString((Object[]) o);
        return String.valueOf(o);
    }

    public static void main(String[] args) {
        System.out.println(show(longestConsecutive(new int[]{100, 4, 200, 1, 3, 2})));
        System.out.println(show(longestConsecutive(new int[]{0, 3, 7, 2, 5, 8, 4, 6, 0, 1})));
        System.out.println(show(longestConsecutive(new int[]{1, 0, 1, 2})));
        System.out.println(show(longestConsecutive(new int[]{12, 5, 3, 20, 6, 4, 13, 5})));
        System.out.println(show(longestConsecutive(new int[]{3, 3, 3, 4, 5, 6})));
        System.out.println(show(longestConsecutive(new int[]{0, -2, 1, -1, 3})));
        System.out.println(show(longestConsecutive(new int[]{})));
    }
}
