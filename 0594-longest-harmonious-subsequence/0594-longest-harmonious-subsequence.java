class Solution {
    public int findLHS(int[] nums) {
        //two pointer approach
        Arrays.sort(nums);

        int left = 0;
        int right = 0;
        int maxLength = 0;

        while(right < nums.length){
        
            if(nums[right] - nums[left] > 1){
                left++;
            }
            else{
                if(nums[right] - nums[left] == 1){
                maxLength = Math.max(maxLength, right - left + 1);
            }
                right++;
            }

        }
        return maxLength;

        //hashmap


    }
}