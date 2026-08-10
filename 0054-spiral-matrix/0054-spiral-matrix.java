class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        
        List<Integer> result = new ArrayList<>();

        int m = matrix.length;
        int n = matrix[0].length;

        int StartingRow = 0;
        int StartingCol = 0;
        int EndingRow = m - 1;
        int EndingCol = n - 1;

        while (StartingRow <= EndingRow && StartingCol <= EndingCol) {
            
            //From left to right --> row-wise from startingcol to endingcol
            for(int col = StartingCol; col <= EndingCol; col++){
                result.add(matrix[StartingRow][col]);
            }
            StartingRow++;
            
            //From top to bottom --> Col-wise from startingrow to endingrow
            for(int row = StartingRow; row <= EndingRow; row++){
                result.add(matrix[row][EndingCol]);
            }
            EndingCol--;
            

            //From right to left --> row-wise from endingcol to startingcol 
            //first check if there is any endingrow to print 
            if(StartingRow <= EndingRow){

            for(int col = EndingCol; col >= StartingCol; col--){
                result.add(matrix[EndingRow][col]);
            }
            EndingRow--;

            }

            //From bottom to top --> col-wise from  Endingrow to startingrow
            //first check if any endingrow to print
            if(StartingCol <= EndingCol){

            for(int row = EndingRow; row >= StartingRow; row--){
                result.add(matrix[row][StartingCol]);
            }
            StartingCol++;
            }
        }
        return result;
    }
}