import java.util.*;

public class LongestMap {
    // longest stretch that adds up to k
    static int longestSubarray(int[] arr, int k) {
        // total -> the first place we saw it
        Map<Integer, Integer> firstSeen = new HashMap<>();
        // a total of 0, before the first number
        firstSeen.put(0, -1);
        int total = 0;
        int longest = 0;
        for (int end = 0; end < arr.length; end++) {
            total += arr[end];
            // was the total k lower before?
            if (firstSeen.containsKey(total - k)) {
                longest = Math.max(longest, end - firstSeen.get(total - k));
            }
            // keep only the first place
            firstSeen.putIfAbsent(total, end);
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
        System.out.println(show(longestSubarray(new int[]{4, -2, 2, 6, 5, -1, 6}, 10)));
        System.out.println(show(longestSubarray(new int[]{10, 5, 2, 7, 1, -10}, 15)));
        System.out.println(show(longestSubarray(new int[]{-5, 8, -14, 2, 4, 12}, -5)));
        System.out.println(show(longestSubarray(new int[]{10, -10, 20, 30}, 5)));
        System.out.println(show(longestSubarray(new int[]{3, -3, 5}, 0)));
        System.out.println(show(longestSubarray(new int[]{4, -1, 6, 2, 3}, 10)));
    }
}
