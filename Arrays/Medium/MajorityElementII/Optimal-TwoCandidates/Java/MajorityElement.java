import java.util.*;

public class MajorityElement {

    // majorityElement: every number that shows up more than n / 3 times
    static List<Integer> majorityElement(int[] nums) {
        // vote: guess two candidates; a different number takes one vote off each
        int candidateA = 0;
        int votesA = 0;
        int candidateB = 0;
        int votesB = 0;
        for (int num : nums) {
            if (num == candidateA) {
                votesA++;
            } else if (num == candidateB) {
                votesB++;
            } else if (votesA == 0) {
                candidateA = num;
                votesA = 1;
            } else if (votesB == 0) {
                candidateB = num;
                votesB = 1;
            } else {
                votesA--;
                votesB--;
            }
        }
        // check: count the two survivors
        int countA = 0;
        int countB = 0;
        for (int num : nums) {
            if (num == candidateA) {
                countA++;
            } else if (num == candidateB) {
                countB++;
            }
        }
        // keep the ones above n / 3
        int limit = nums.length / 3;
        List<Integer> result = new ArrayList<>();
        if (countA > limit) {
            result.add(candidateA);
        }
        if (countB > limit) {
            result.add(candidateB);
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
