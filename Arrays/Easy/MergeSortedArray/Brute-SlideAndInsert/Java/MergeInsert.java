import java.util.*;

public class MergeInsert {
    // merge: both lists end up in nums1, sorted
    static void merge(int[] nums1, int m, int[] nums2, int n) {
        // take the numbers of the second list, one by one
        for (int second = 0; second < n; second++) {
            int number = nums2[second];
            // start at the next empty seat
            int seat = m + second;
            // slide every bigger number one seat right
            while (seat > 0 && nums1[seat - 1] > number) {
                nums1[seat] = nums1[seat - 1];
                seat--;
            }
            // now the number goes in
            nums1[seat] = number;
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
