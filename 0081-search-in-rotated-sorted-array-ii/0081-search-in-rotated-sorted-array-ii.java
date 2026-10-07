class Solution {
    public boolean search(int[] nums, int target) {
        int n = nums.length;
        int s = 0;
        int e = n-1;

        while(s<=e){
            int mid = s+(e-s)/2;

            if (nums[mid] == target) {
                return true;
            }

            if (nums[s] == nums[mid] && nums[mid] == nums[e]) {
                s++;
                e--;
                continue;
            }

            //Left Half is sorted
            if(nums[s] <= nums[mid]){
            if(nums[s] <= target && target < nums[mid]){
                e = mid - 1;
            }
            else {
                s = mid + 1;
            }
            }
            //Right halff is sorted 
            else {
                if(nums[mid] < target && target <= nums[e]){
                    s = mid + 1;
                }
                else{
                    e = mid - 1;
                }
            }
        }
        return false;
    }
}