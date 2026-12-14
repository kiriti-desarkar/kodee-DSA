import java.util.*;

public class InversionCountBrute {
    // inversionCount: count the pairs that are out of order
    static int inversionCount(int[] arr) {
        // brute: check every pair
        long pairs = 0;
        for (int first = 0; first < arr.length; first++) {
            for (int second = first + 1; second < arr.length; second++) {
                if (arr[first] > arr[second]) {
                    pairs++;
                }
            }
        }
        return (int) pairs;
    }

    static String show(Object o) {
        if (o instanceof int[]) return java.util.Arrays.toString((int[]) o);
        if (o instanceof long[]) return java.util.Arrays.toString((long[]) o);
        if (o instanceof boolean[]) return java.util.Arrays.toString((boolean[]) o);
        if (o instanceof Object[]) return java.util.Arrays.deepToString((Object[]) o);
        return String.valueOf(o);
    }

    public static void main(String[] args) {
        System.out.println(show(inversionCount(new int[]{2, 4, 1, 3, 5})));
        System.out.println(show(inversionCount(new int[]{2, 3, 4, 5, 6})));
        System.out.println(show(inversionCount(new int[]{10, 10, 10})));
        System.out.println(show(inversionCount(new int[]{7, 3, 8, 2, 6, 1})));
        System.out.println(show(inversionCount(new int[]{2, 6, 4, 9, 4, 7})));
        System.out.println(show(inversionCount(new int[]{6, 5, 4, 3, 2, 1})));
        System.out.println(show(inversionCount(new int[]{1})));
    }
}
