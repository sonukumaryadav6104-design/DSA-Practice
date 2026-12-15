class Solution {

    public void dfs(int[][] land, int r, int c, int n, int m, boolean[][] vis, int[] ans) {

        if (r < 0 || c < 0 || r >= n || c >= m || land[r][c] == 0 || vis[r][c]) {
            return;
        }

        vis[r][c] = true;

        
        ans[0] = Math.max(ans[0], r);
        ans[1] = Math.max(ans[1], c);

        dfs(land, r + 1, c, n, m, vis, ans);
        dfs(land, r, c + 1, n, m, vis, ans);
    }

    public int[][] findFarmland(int[][] land) {

        int n = land.length;
        int m = land[0].length;

        boolean[][] vis = new boolean[n][m];

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            
            for (int j = 0; j < m; j++) {

                if (land[i][j] == 1 && !vis[i][j]) {

                    int r1 = i;
                    int c1 = j;

                    int[] ans = {i, j};

                    dfs(land, i, j, n, m, vis, ans);

                    int r2 = ans[0];
                    int c2 = ans[1];

                    result.add(new int[]{r1, c1, r2, c2});
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}