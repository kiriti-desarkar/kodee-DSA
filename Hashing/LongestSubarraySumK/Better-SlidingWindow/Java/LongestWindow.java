import java.util.*;

public class LongestWindow {
    // no negative numbers in this version
    static int longestSubarray(int[] arr, int k) {
        int start = 0;
        int total = 0;
        int longest = 0;
        for (int end = 0; end < arr.length; end++) {
            total += arr[end];
            // too much? drop from the left
            while (total > k && start <= end) {
                total -= arr[start];
                start++;
            }
            if (total == k) {
                longest = Math.max(longest, end - start + 1);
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
        System.out.println(show(longestSubarray(new int[]{4, 1, 2, 6, 3, 1, 5}, 10)));
        System.out.println(show(longestSubarray(new int[]{12, 4, 6}, 10)));
        System.out.println(show(longestSubarray(new int[]{4, 4, 4}, 10)));
        System.out.println(show(longestSubarray(new int[]{0, 0, 5, 0, 0}, 5)));
        System.out.println(show(longestSubarray(new int[]{0, 0, 0}, 0)));
    }
}
