class Solution {
    public int trap(int[] height) {
        int n = height.length-1;
        //intialize two pointers
        int left = 0;
        int right = n;

        //intialize leftmax and rightmax 
        int leftMax = 0;
        int rightMax = 0;

        int totalWater = 0;

        //find totalwater collected
        while(left < right){
            if(height[left] <= height[right]){
                leftMax = Math.max(leftMax,height[left]);
                totalWater += leftMax - height[left];
                left++;
            }
            else{
                rightMax = Math.max(rightMax,height[right]);
                totalWater += rightMax - height[right];
                right--;
            }
        }
        return totalWater;
    }
}