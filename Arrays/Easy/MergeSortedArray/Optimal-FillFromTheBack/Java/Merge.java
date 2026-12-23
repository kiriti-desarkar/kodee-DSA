import java.util.*;

public class Merge {
    // merge: both lists end up in nums1, sorted
    static void merge(int[] nums1, int m, int[] nums2, int n) {
        // start at the last number of each list
        int first = m - 1;
        int second = n - 1;
        // and at the last empty seat
        int seat = m + n - 1;
        // while anyone in nums2 is waiting
        while (second >= 0) {
            // the bigger one takes the seat
            if (first >= 0 && nums1[first] > nums2[second]) {
                nums1[seat] = nums1[first];
                first--;
            } else {
                nums1[seat] = nums2[second];
                second--;
            }
            // next seat, one step left
            seat--;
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
