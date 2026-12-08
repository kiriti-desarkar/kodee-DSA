import java.util.*;

public class MajorityElementBetter {

    // majorityElement: every number that shows up more than n / 3 times
    static List<Integer> majorityElement(int[] nums) {
        // keep the ones above n / 3
        int limit = nums.length / 3;
        List<Integer> result = new ArrayList<>();
        // better: a map counts every number; add it as it passes the limit
        Map<Integer, Integer> copiesOf = new HashMap<>();
        for (int num : nums) {
            int copies = copiesOf.getOrDefault(num, 0) + 1;
            copiesOf.put(num, copies);
            if (copies == limit + 1) {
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
