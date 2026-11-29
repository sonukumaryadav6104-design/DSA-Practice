
class Solution {

    int[] parent;
    int[] rank;

    public int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
        
    }

    public void union(int x, int y) {

        int px = find(x);
        int py = find(y);

        if (px == py) return;

        if (rank[px] < rank[py]) {
            parent[px] = py;
        }
        else if (rank[px] > rank[py]) {
            parent[py] = px;
        }
        else {
            parent[py] = px;
            rank[px]++;
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions,
                                    int[][] requests) {

        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        int idx = 0;

        for (int[] req : requests) {

            int u = req[0];
            int v = req[1];

            int pu = find(u);
            int pv = find(v);

            boolean valid = true;

            for (int[] res : restrictions) {

                int r1 = find(res[0]);
                int r2 = find(res[1]);

                if ((pu == r1 && pv == r2) ||
                    (pu == r2 && pv == r1)) {

                    valid = false;
                    break;
                }
            }

            if (valid) {
                union(pu, pv);
                ans[idx] = true;
            }

            idx++;
        }

        return ans;
    }
}

// Brute-Force Approach 
// class Solution {
//     public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

//         boolean[][] connected = new boolean[n][n];

//         boolean[] ans = new boolean[requests.length];

//         for (int i = 0; i < n; i++) {
//             connected[i][i] = true;
//         }

//         int idx = 0;

//         for (int[] req : requests) {

//             int first = req[0];
//             int second = req[1];

//             boolean valid = true;

//             for (int[] res : restrictions) {

//                 int r1 = res[0];
//                 int r2 = res[1];

//                 if ((connected[first][r1] && connected[second][r2]) ||
//                     (connected[first][r2] && connected[second][r1])) {

//                     valid = false;
//                     break;
//                 }
//             }

//             if (valid) {

//                 ans[idx] = true;

         
//                 for (int i = 0; i < n; i++) {

//                     if (connected[first][i] || connected[second][i]) {

//                         for (int j = 0; j < n; j++) {

//                             if (connected[first][j] || connected[second][j]) {
//                                 connected[i][j] = true;
//                                 connected[j][i] = true;
//                             }
//                         }
//                     }
//                 }
//             }

//             idx++;
//         }

//         return ans;
//     }
// }

// Time: \(O(Q \times (R + n^2))\)



// Space: \(O(n^2)\)
