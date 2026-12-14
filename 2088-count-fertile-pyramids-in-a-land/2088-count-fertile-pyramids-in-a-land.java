class Solution {
    public int countPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int ans = 0;

        // Count upright pyramids
        int[][] dp = new int[m][n];

        for (int r = m - 1; r >= 0; r--) {
            
            for (int c = 0; c < n; c++) {

                if (grid[r][c] == 1) {

                    dp[r][c] = 1;

                    if (r + 1 < m && c - 1 >= 0 && c + 1 < n) {

                        dp[r][c] += Math.min( dp[r + 1][c],
                            Math.min(dp[r + 1][c - 1], dp[r + 1][c + 1])
                        );
                    }

                    ans += dp[r][c] - 1;
                }
            }
        }

        // Reset DP for inverted pyramids
        dp = new int[m][n];

        for (int r = 0; r < m; r++) {

            for (int c = 0; c < n; c++) {

                if (grid[r][c] == 1) {

                    dp[r][c] = 1;

                    if (r - 1 >= 0 && c - 1 >= 0 && c + 1 < n) {

                        dp[r][c] += Math.min( dp[r - 1][c],
                            Math.min(dp[r - 1][c - 1], dp[r - 1][c + 1])
                        );
                    }

                    ans += dp[r][c] - 1;
                }
            }
        }

        return ans;
    }
}