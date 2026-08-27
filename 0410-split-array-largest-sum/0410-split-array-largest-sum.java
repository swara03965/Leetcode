class Solution {

    static boolean IsValid (int [] nums, int k, int mid){
        int n = nums.length;
        int StudentCount = 1;
        int pages = 0;
        for(int i = 0; i<n; i++){
            if(pages + nums[i] <= mid){
                pages = pages + nums[i];
            }
            else{
                StudentCount ++;
                if(StudentCount > k || mid < nums[i]){
                    return false;
                }
                else{
                    pages = 0;
                    pages += nums[i];
                }
            }
        }
        return true;
    }

    public int splitArray(int[] nums, int k) {
        int n = nums.length;
        int s = 0;
        int sum = 0;
        for(int i=0; i<n; i++){
            sum += nums[i];
            s = Math.max(s, nums[i]);
        }
        int e = sum, ans = -1;
        while(s<=e){
            int mid = s+(e-s)/2;
            if(IsValid(nums,k,mid)){
                ans = mid;
                e = mid-1;
            }
            else{
                s = mid+1;
            }
        }
        return ans;
    }
}