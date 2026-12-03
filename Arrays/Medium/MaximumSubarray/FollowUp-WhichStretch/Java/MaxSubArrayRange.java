class Solution {
    // maxSubArrayRange: Kadane's + where the best stretch starts and ends
    public int[] maxSubArrayRange(int[] nums) {
        int best = nums[0];
        int total = 0;
        // start = where the current stretch began
        int start = 0, bestStart = 0, bestEnd = 0;
        for (int end = 0; end < nums.length; end++) {
            total += nums[end];
            if (total > best) {
                best = total;
                bestStart = start;
                bestEnd = end;
            }
            // after a drop, the next stretch starts on the next number
            if (total < 0) {
                total = 0;
                start = end + 1;
            }
        }
        return new int[]{bestStart, bestEnd};
    }
}

// Run it locally: javac MaxSubArrayRange.java && java Main
class Main {
    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(new Solution().maxSubArrayRange(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4})));
        System.out.println(java.util.Arrays.toString(new Solution().maxSubArrayRange(new int[]{1})));
        System.out.println(java.util.Arrays.toString(new Solution().maxSubArrayRange(new int[]{5, 4, -1, 7, 8})));
        System.out.println(java.util.Arrays.toString(new Solution().maxSubArrayRange(new int[]{-4, -2, -7, -1, -5, -3})));
    }
}
