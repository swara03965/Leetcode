class Solution {
    public int maxSubArray(int[] nums) {
        
        int sum = 0;
        int maxSum = Integer.MIN_VALUE;
        int n = nums.length;
        
        for(int num:nums){
            //add sum
            sum += num;

            //update max
            maxSum = Math.max(maxSum,sum);

            //condition to avoid negative subarray
            if(sum<0){
                sum = 0;
            }
        }
        return maxSum;
    }
}