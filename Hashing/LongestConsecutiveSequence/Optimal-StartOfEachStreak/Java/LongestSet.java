import java.util.*;

public class LongestSet {
    // length of the longest streak
    static int longestConsecutive(int[] nums) {
        // a set: repeats fall out
        Set<Integer> numbers = new HashSet<>();
        for (int num : nums) {
            numbers.add(num);
        }
        int longest = 0;
        // go over the set, not the list
        for (int number : numbers) {
            // no number before it? start here
            if (!numbers.contains(number - 1)) {
                // count to the right
                int length = 1;
                while (numbers.contains(number + length)) {
                    length++;
                }
                // keep the longest
                longest = Math.max(longest, length);
            }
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
