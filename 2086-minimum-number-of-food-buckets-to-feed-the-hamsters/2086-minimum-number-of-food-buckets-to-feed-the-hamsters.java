
class Solution {
    public int minimumBuckets(String s) {

        int n = s.length();
        char[] arr = s.toCharArray();

        int ans = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] == 'H') {

              
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }

               
                if (i < n - 1 && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    ans++;
                }

          
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    ans++;
                }

          
                else {
                    return -1;
                }
            }
        }

        return ans;
    }
}
