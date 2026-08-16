class Solution {
    public int findPeakElement(int[] nums) {
        
        int n = nums.length-1;
        int s = 0;
        int e = n-1;

        while(s<=e){
            int mid = s+(e-s)/2;

            if(nums[mid] < nums[mid+1]){
                //We're going uphill so there can be peak 
                //move right to find peak
                s = mid + 1;
            }

            else{
                //mid[i] > mid[i+1];
                // we are going downhill
                //move left
                e = mid - 1;
            }
        }
        return s;
    }
}