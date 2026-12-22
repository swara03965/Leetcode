class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        
        Arrays.sort(nums);


        int poss1 = (nums[n-1] - 1) * (nums[n-2] - 1);
        int poss2 = (nums[0] - 1) * (nums[1] - 1);

        return Math.max(poss1,poss2);
    }
}