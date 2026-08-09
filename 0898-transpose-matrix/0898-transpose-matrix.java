class Solution {
    public int[][] transpose(int[][] matrix) {
        
        if(matrix == null || matrix.length == 0){
            return new int[0][0];
        }

        //Original Array :
        int TotalRows = matrix.length;
        int TotalCols = matrix[0].length;

        //New Array : 
        int NewTotalRows = TotalCols;
        int NewTotalCols = TotalRows;
        int ans[][] = new int[NewTotalRows][NewTotalCols];

        //Actual logic to solve :
        for(int i=0; i<TotalRows; i++){
            for(int j=0; j<TotalCols; j++){
                ans[j][i] = matrix[i][j];
            }
        }
        return ans;
    }
}