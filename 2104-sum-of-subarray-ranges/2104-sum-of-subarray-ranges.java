class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        int totalSubarrays = n * (n + 1) / 2;

        long[] mini = new long[totalSubarrays];
        long[] maxi = new long[totalSubarrays];
        
        int idx = 0; 
        
        for (int i = 0; i < n; i++) {
           
            long mi = nums[i];
            long ma = nums[i];
            
            for (int j = i; j < n; j++) {
               
                mi = Math.min(mi, nums[j]);
                ma = Math.max(ma, nums[j]);
                
                mini[idx] = mi;
                maxi[idx] = ma;
                idx++;
            } 
        }
        
        long sum = 0;
        for (int i = 0; i < totalSubarrays; i++) {
            sum += maxi[i] - mini[i];
        }

        return sum;
    }
}
