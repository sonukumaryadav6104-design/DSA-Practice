class Solution {
    public int findCenter(int[][] edges) {
        
        int m = edges.length;

        for(int i = 0; i < m; i++) {
            for(int j = i + 1; j < m; j++) {
               int u1 = edges[i][0], v1 = edges[i][1];
               int u2 = edges[j][0], v2 = edges[j][1];
 
               if(u1==u2 ||u1 == v2){
                return u1;
               }
               else{
                return v1;
               }
            }
        }
        return 0;
   }
}