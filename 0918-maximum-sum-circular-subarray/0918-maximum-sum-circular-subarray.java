class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int totalsum = nums[0];
        int currMax = nums[0], maxsum = nums[0];
        int currMin = nums[0], minsum = nums[0];

        for(int i = 1; i < nums.length; i++){
            totalsum += nums[i];

            currMax = Math.max(nums[i], nums[i] + currMax);
            currMin = Math.min(nums[i], nums[i] + currMin);

            maxsum = Math.max(maxsum , currMax);
            minsum = Math.min(minsum , currMin);

        }if(maxsum < 0){
            return maxsum;
        }
        return Math.max(maxsum, totalsum - minsum);
    }
}