class Solution {
    // maxSubArray: Kadane's, one running total, one pass
    public int maxSubArray(int[] nums) {
        // best starts at the first number, never 0
        int best = nums[0];
        int total = 0;
        for (int num : nums) {
            total += num;
            if (total > best) best = total;
            // a negative total only hurts what comes next
            if (total < 0) total = 0;
        }
        return best;
    }
}

// Run it locally: javac MaxSubArrayOptimal.java && java Main
class Main {
    public static void main(String[] args) {
        System.out.println(new Solution().maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
        System.out.println(new Solution().maxSubArray(new int[]{1}));
        System.out.println(new Solution().maxSubArray(new int[]{5, 4, -1, 7, 8}));
        System.out.println(new Solution().maxSubArray(new int[]{-4, -2, -7, -1, -5, -3}));
    }
}
