class Solution {

    static int solve(int[] nums, int index){
        //Base Case
        if(index >= nums.length){
            return 0;
        }
        //first case to be included and call recursive
        int includeAns = nums[index] + solve(nums, index+2);

        //first case to be excluded and call recursive
        int excludeAns = 0 + solve(nums,index+1);

        int FinalAns = Math.max(includeAns,excludeAns);
        return FinalAns;
    }


    public int rob(int[] nums) {
        // int index = 0;
        // int ans = solve(nums,index);
        // return ans;

        int prev1 = 0;
        int prev2 = 0;

        for (int num : nums) {
            int current = Math.max(num + prev2, prev1);

            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
}