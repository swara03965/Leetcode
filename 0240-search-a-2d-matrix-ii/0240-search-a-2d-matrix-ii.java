class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        
        int totalRow = matrix.length;
        int totalCol = matrix[0].length;

        // To find top most corner element to start
        int row = 0;
        int col = totalCol -1 ;

        // to check if row checks until last row e.g 4
        //to check if col checks until first col
        while(row < totalRow && col >= 0){
            if (matrix[row][col] == target){
                return true;
            }
            else if (matrix[row][col] > target){
                col --;
            }
            else{
                row ++;
            }
        }
        return false;
    }
}