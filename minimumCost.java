class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        for (int r = 1; r <= n; r++) {
            dp[r] = Long.MAX_VALUE;
            for (int j = 0; j < r; j++) {
                long subarrayCost = prefNums[r] * (prefCost[r] - prefCost[j]);
                long kPenalty = (long) k * (prefCost[n] - prefCost[j]);
                dp[r] = Math.min(dp[r], dp[j] + subarrayCost + kPenalty);
            }
        }

        return dp[n];
    }
}
