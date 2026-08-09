class Solution {
    public void rotate(int[][] matrix) {

        int n = matrix.length;

        //Transpose a matrix in place
        
        for(int row=0; row<n; row++){
            for(int col=row+1; col<n; col++){
                //swap matrices
                int temp = matrix[row][col];
                matrix[row][col] = matrix[col][row];
                matrix[col][row] = temp;
            }
        }

        //Reverse row 
        for(int row=0; row<n; row++){
            int StartCol=0;
            int EndCol=n-1;

            while(StartCol <= EndCol){
                int temp = matrix[row][StartCol];
                matrix[row][StartCol] = matrix[row][EndCol];
                matrix[row][EndCol] = temp;

                StartCol++;
                EndCol--;
            }
        }
    }
}