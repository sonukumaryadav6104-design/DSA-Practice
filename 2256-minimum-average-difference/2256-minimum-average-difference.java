
class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        long[] prefixsum = new long[n];
        long[] suffixsum = new long[n];

        prefixsum[0] = nums[0];

        for (int i = 1; i < n; i++) {
            prefixsum[i] = prefixsum[i - 1] + nums[i];
        }

        suffixsum[n - 1] = nums[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            suffixsum[i] = suffixsum[i + 1] + nums[i];
        }

        long ans = Long.MAX_VALUE;
        int index = 0;

        for (int i = 0; i < n; i++) {

            long leftAvg = prefixsum[i] / (i + 1);

            long rightAvg = (i == n - 1)
                ? 0
                : suffixsum[i + 1] / (n - i - 1);

            long average = Math.abs(leftAvg - rightAvg);

            if (average < ans) {
                ans = average;
                index = i;
            }
        }

        return index;
    }
}
