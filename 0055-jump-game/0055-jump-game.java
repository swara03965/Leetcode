class Solution {
    public boolean canJump(int[] nums) {
        int[] memo = new int[nums.length];
        return helper(nums, 0,memo);
    }

    public boolean helper(int[] nums, int i, int[] memo) {

    if (i >= nums.length - 1) {
        return true;
    }

    if (memo[i] != 0) {
        return memo[i] == 1;
    }

    for (int j = 1; j <= nums[i]; j++) {
        int nextIndex = i + j;

        if (helper(nums, nextIndex, memo)) {
            memo[i] = 1;
            return true;
        }
    }

    memo[i] = -1;
    return false;
}
}