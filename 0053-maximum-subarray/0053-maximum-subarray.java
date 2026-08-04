class Solution {
    public int maxSubArray(int[] nums) {
        
        int sum = 0;
        int maxSum = Integer.MIN_VALUE;
        int n = nums.length;
        
        for(int i=0; i<n; i++){
            //add sum
            sum = sum + nums[i];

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