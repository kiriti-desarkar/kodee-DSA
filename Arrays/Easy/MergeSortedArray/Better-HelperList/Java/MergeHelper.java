import java.util.*;

public class MergeHelper {
    // merge: both lists end up in nums1, sorted
    static void merge(int[] nums1, int m, int[] nums2, int n) {
        // copy the real numbers of the first list
        int[] helper = new int[m];
        for (int spot = 0; spot < m; spot++) {
            helper[spot] = nums1[spot];
        }
        // start at the first number of each list
        int first = 0;
        int second = 0;
        // and at the first seat
        int seat = 0;
        // until every seat is full
        while (seat < m + n) {
            // the smaller one takes the seat
            if (second == n || (first < m && helper[first] < nums2[second])) {
                nums1[seat] = helper[first];
                first++;
            } else {
                nums1[seat] = nums2[second];
                second++;
            }
            // next seat, one step right
            seat++;
        }
    }

    static String show(Object o) {
        if (o instanceof int[]) return java.util.Arrays.toString((int[]) o);
        if (o instanceof long[]) return java.util.Arrays.toString((long[]) o);
        if (o instanceof boolean[]) return java.util.Arrays.toString((boolean[]) o);
        if (o instanceof Object[]) return java.util.Arrays.deepToString((Object[]) o);
        return String.valueOf(o);
    }

    public static void main(String[] args) {
        { int[] arg0 = new int[]{1, 2, 3, 0, 0, 0}; int arg1 = 3; int[] arg2 = new int[]{2, 5, 6}; int arg3 = 3; merge(arg0, arg1, arg2, arg3); System.out.println(show(arg0)); }
        { int[] arg0 = new int[]{1}; int arg1 = 1; int[] arg2 = new int[]{}; int arg3 = 0; merge(arg0, arg1, arg2, arg3); System.out.println(show(arg0)); }
        { int[] arg0 = new int[]{0}; int arg1 = 0; int[] arg2 = new int[]{1}; int arg3 = 1; merge(arg0, arg1, arg2, arg3); System.out.println(show(arg0)); }
        { int[] arg0 = new int[]{2, 5, 9, 12, 0, 0, 0}; int arg1 = 4; int[] arg2 = new int[]{1, 7, 8}; int arg3 = 3; merge(arg0, arg1, arg2, arg3); System.out.println(show(arg0)); }
        { int[] arg0 = new int[]{2, 5, 9, 0, 0}; int arg1 = 3; int[] arg2 = new int[]{1, 7}; int arg3 = 2; merge(arg0, arg1, arg2, arg3); System.out.println(show(arg0)); }
        { int[] arg0 = new int[]{-4, 0, 0, 0}; int arg1 = 2; int[] arg2 = new int[]{0, 5}; int arg3 = 2; merge(arg0, arg1, arg2, arg3); System.out.println(show(arg0)); }
        { int[] arg0 = new int[]{0, 0}; int arg1 = 0; int[] arg2 = new int[]{3, 6}; int arg3 = 2; merge(arg0, arg1, arg2, arg3); System.out.println(show(arg0)); }
    }
}
