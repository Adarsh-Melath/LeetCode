class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left = 0;
        int currentSum = 0;

        int minLen = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            currentSum += nums[i];

            while (currentSum >= target) {

                minLen = Math.min(minLen, i - left + 1);
                currentSum -= nums[left];
                left++;
            }
        }

        return minLen != Integer.MAX_VALUE ? minLen : 0;
    }
}