class Solution {

    //Using Recursion
    static int Solve(int[] nums, int target, int s, int e){
        //Base Case
        if(s>e){
            return s;
        }

        //1 case processing 
        int mid = s+(e-s)/2;

        if(nums[mid]==target){
            return mid;
        }
        if(nums[mid] > target){
            e = mid - 1;
        }
        else{
            s = mid + 1;
        }
 
        //Recusrive call
        int ans = Solve(nums,target,s,e);
        return ans;


    }
    public int searchInsert(int[] nums, int target) {
        int s = 0;
        int e = nums.length-1;

        int ans = Solve(nums,target,s,e);
        return ans;

        // while(s<=e){
        //     int mid = s+(e-s)/2;

        //     if(nums[mid]==target){
        //         return mid;
        //     }
        //     else if(nums[mid] > target){
        //         e = mid - 1;
        //     }
        //     else{
        //         s = mid + 1;
        //     }
        // }
        // return s;
    }
}