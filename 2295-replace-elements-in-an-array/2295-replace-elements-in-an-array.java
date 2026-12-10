
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int[] curr : operations) {

            int first = curr[0];
            int second = curr[1];

            int index = map.get(first);

            nums[index] = second;

            map.remove(first);
            map.put(second, index);
        }

        return nums;
    }
}
