class Solution {
    public int matrixSum(int[][] nums) {
        
        int score = 0;

        //To sort the array To find largest no in each row 
        for(int [] row : nums) {
            Arrays.sort(row);
        }

        // Start from the largest element of each row
        for (int col = nums[0].length - 1; col >= 0; col--) {
            int max = 0;


        // Find largest number in this column
        for (int row = 0; row < nums.length; row++) {
                max = Math.max(max, nums[row][col]);
            }

            score += max;
        }

        return score;
    }
}