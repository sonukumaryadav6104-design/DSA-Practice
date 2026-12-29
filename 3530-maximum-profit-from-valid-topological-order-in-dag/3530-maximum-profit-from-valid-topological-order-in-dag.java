class Solution {
    
    private int[] memo = new int[1 << 22];

    private int solve(int mask , int n,int[] inDeg , int[][] adj , int[] score){
      
       if(mask == (1<<n)-1){
        return 0;
       }

       if(memo[mask] != -1){
        return memo[mask];
       }

       int pos = Integer.bitCount(mask) + 1;
       int best = 0;

       for(int i = 0;i<n;i++){
        if((mask & (1<<i)) != 0 ){
            continue;
        }
        if(inDeg[i] != 0){
            continue;
        }
        int[] children = adj[i];

        for(int child : children){
            inDeg[child]--;


        }
        best = Math.max(best,score[i] * pos + solve(mask | (1<<i) , n , inDeg , adj ,score));

        for(int child : children){
            inDeg[child]++;
        }
       }
       return memo[mask] = best;

    }

    public int maxProfit(int n, int[][] edges, int[] score) {
       
       int[] outDeg = new int[n];
       int[] inDeg = new int[n];

       for(int[] edge: edges){
         outDeg[edge[0]]++;
         inDeg[edge[1]]++;
       }

       int[][] adj = new int[n][];
       for(int i = 0;i<n;i++){
        adj[i] = new int[outDeg[i]];

       }

       int[] fill = new int[n];
       for(int[] edge : edges){
        int u = edge[0];
        int v = edge[1];
        adj[u][fill[u]++] = v;
       }

       Arrays.fill(memo , -1);

       return solve(0 , n , inDeg , adj , score);
    }
}