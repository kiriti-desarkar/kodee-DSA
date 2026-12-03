class Solution {
    // maxSubArray: a running total for every start
    public int maxSubArray(int[] nums) {
        int best = nums[0];
        for (int start = 0; start < nums.length; start++) {
            // each start gets a fresh running total
            int total = 0;
            for (int end = start; end < nums.length; end++) {
                total += nums[end];
                if (total > best) best = total;
            }
        }
        return best;
    }
}

// Run it locally: javac MaxSubArrayBetter.java && java Main
class Main {
    public static void main(String[] args) {
        System.out.println(new Solution().maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
        System.out.println(new Solution().maxSubArray(new int[]{1}));
        System.out.println(new Solution().maxSubArray(new int[]{5, 4, -1, 7, 8}));
        System.out.println(new Solution().maxSubArray(new int[]{-4, -2, -7, -1, -5, -3}));
    }
}
