import java.util.Arrays;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        // Build 1-indexed prefix sums using long to prevent overflow
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        // dp[i] = minimum cost to partition suffix nums[i..n-1]
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[n] = 0;

        // Fill DP table backwards from n - 1 down to 0
        for (int i = n - 1; i >= 0; i--) {
            long suffixCostSum = prefixCost[n] - prefixCost[i];
            for (int j = i; j < n; j++) {
                long subarrayCostSum = prefixCost[j + 1] - prefixCost[i];
                long currentCost = prefixNums[j + 1] * subarrayCostSum 
                                 + (long) k * suffixCostSum 
                                 + dp[j + 1];
                dp[i] = Math.min(dp[i], currentCost);
            }
        }

        return dp[0];
    }
}
