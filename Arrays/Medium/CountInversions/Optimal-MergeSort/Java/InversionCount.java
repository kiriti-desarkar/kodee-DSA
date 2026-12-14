import java.util.*;

public class InversionCount {
    // inversionCount: count the pairs that are out of order
    static int inversionCount(int[] arr) {
        // count in long: it can pass two billion
        long pairs = sortCount(arr, 0, arr.length - 1);
        return (int) pairs;
    }

    // sort left to right, and count its pairs
    static long sortCount(int[] arr, int left, int right) {
        // one number has no pairs
        if (left >= right) {
            return 0;
        }
        // ask each half the same question
        int mid = left + (right - left) / 2;
        long pairs = sortCount(arr, left, mid);
        pairs += sortCount(arr, mid + 1, right);
        // then count across the two sorted halves
        pairs += mergeCount(arr, left, mid, right);
        return pairs;
    }

    // merge two sorted halves, counting across them
    static long mergeCount(int[] arr, int left, int mid, int right) {
        int[] merged = new int[right - left + 1];
        int leftSpot = left;
        int rightSpot = mid + 1;
        int spot = 0;
        long pairs = 0;
        // the smaller front goes first
        while (leftSpot <= mid && rightSpot <= right) {
            if (arr[leftSpot] <= arr[rightSpot]) {
                merged[spot] = arr[leftSpot];
                leftSpot++;
            } else {
                // every left number still waiting is bigger
                pairs += mid - leftSpot + 1;
                merged[spot] = arr[rightSpot];
                rightSpot++;
            }
            spot++;
        }
        // copy the leftovers
        while (leftSpot <= mid) {
            merged[spot] = arr[leftSpot];
            leftSpot++;
            spot++;
        }
        while (rightSpot <= right) {
            merged[spot] = arr[rightSpot];
            rightSpot++;
            spot++;
        }
        // put the sorted numbers back
        for (int copy = 0; copy < merged.length; copy++) {
            arr[left + copy] = merged[copy];
        }
        return pairs;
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
