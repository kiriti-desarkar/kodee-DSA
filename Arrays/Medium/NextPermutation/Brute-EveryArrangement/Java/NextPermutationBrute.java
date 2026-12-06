class Solution {
    // nextPermutation: the next bigger arrangement, in place
    public void nextPermutation(int[] nums) {
        // brute: every arrangement in a list, sorted smallest first
        java.util.List<int[]> rows = new java.util.ArrayList<>();
        buildRows(nums.clone(), 0, rows);
        rows.sort(java.util.Arrays::compare);
        // answer = the first row bigger than ours, else wrap to the smallest
        int[] answer = rows.get(0);
        for (int[] row : rows) {
            if (java.util.Arrays.compare(row, nums) > 0) {
                answer = row;
                break;
            }
        }
        // copy the answer into nums
        for (int place = 0; place < nums.length; place++) {
            nums[place] = answer[place];
        }
    }
    // buildRows: every number takes a turn in this place
    void buildRows(int[] digits, int place, java.util.List<int[]> rows) {
        if (place == digits.length) {
            rows.add(digits.clone());
            return;
        }
        for (int pick = place; pick < digits.length; pick++) {
            int held = digits[place];
            digits[place] = digits[pick];
            digits[pick] = held;
            buildRows(digits, place + 1, rows);
            digits[pick] = digits[place];
            digits[place] = held;
        }
    }
}

// Run it locally: javac NextPermutationBrute.java && java Main
class Main {
    static void run(int[] nums) {
        new Solution().nextPermutation(nums);
        System.out.println(java.util.Arrays.toString(nums));
    }

    public static void main(String[] args) {
        run(new int[]{1, 2, 3});
        run(new int[]{3, 2, 1});
        run(new int[]{1, 1, 5});
        run(new int[]{2, 4, 5, 3, 1});
    }
}
