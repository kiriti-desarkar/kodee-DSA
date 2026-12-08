import java.util.*;

public class MajorityElementBrute {

    // majorityElement: every number that shows up more than n / 3 times
    static List<Integer> majorityElement(int[] nums) {
        // keep the ones above n / 3
        int limit = nums.length / 3;
        List<Integer> result = new ArrayList<>();
        // brute: for each number, walk the whole list and count its copies
        for (int num : nums) {
            int copies = 0;
            for (int other : nums) {
                if (other == num) {
                    copies++;
                }
            }
            // more than the limit, and not added yet? add it
            if (copies > limit && !result.contains(num)) {
                result.add(num);
            }
        }
        return result;
    }

    static String show(Object o) {
        if (o instanceof int[]) return java.util.Arrays.toString((int[]) o);
        if (o instanceof long[]) return java.util.Arrays.toString((long[]) o);
        if (o instanceof boolean[]) return java.util.Arrays.toString((boolean[]) o);
        if (o instanceof Object[]) return java.util.Arrays.deepToString((Object[]) o);
        return String.valueOf(o);
    }

    public static void main(String[] args) {
        System.out.println(show(majorityElement(new int[]{3, 2, 3})));
        System.out.println(show(majorityElement(new int[]{1})));
        System.out.println(show(majorityElement(new int[]{1, 2})));
        System.out.println(show(majorityElement(new int[]{1, 1, 1, 3, 3, 2, 2, 2})));
        System.out.println(show(majorityElement(new int[]{1, 1, 2, 2, 2})));
        System.out.println(show(majorityElement(new int[]{0, 0, 0})));
        System.out.println(show(majorityElement(new int[]{1, 2, 3, 1, 2, 3})));
        System.out.println(show(majorityElement(new int[]{1, 2, 3, 3, 3, 3})));
    }
}
