class Solution {
    public long maxProduct(int[] nums) {

        long first = 0;
        long second = 0;

        for (int num : nums) {

            long val = Math.abs((long) num);

            if (val >= first) {
                second = first;
                first = val;
            }
            else if (val > second) {
                second = val;
            }
        }

        return first * second * 100000L;
    }
}


// class Solution {
//     public long maxProduct(int[] nums) {

//         int n = nums.length;
//         long max = 0;

//         for (int i = 0; i < n; i++) {

//             for (int j = i + 1; j < n; j++) {

//                 long product = (long) nums[i] * nums[j];

//                 if (Math.abs(product) > max) {
//                     max = Math.abs(product);
//                 }
//             }
//         }

//         return max * 100000L;
//     }
// }