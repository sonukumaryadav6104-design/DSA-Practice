
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] pre = new long[n + 1];
        long[] co = new long[n + 1];

       
        for (int i = 0; i < n; i++) {
            pre[i + 1] = pre[i] + nums[i];
            co[i + 1] = co[i] + cost[i];
        }

        long[] dp = new long[n + 1];

        Arrays.fill(dp, Long.MAX_VALUE);

        dp[0] = 0;

        for (int i = 1; i <= n; i++) {

            for (int j = 0; j < i; j++) {

                long sum = pre[i];

                long costSum = co[i] - co[j];

                long extra = (long) k * (co[n] - co[j]);

                long curr = dp[j] + sum * costSum + extra;

                dp[i] = Math.min(dp[i], curr);
            }
        }

        return dp[n];
    }
}
