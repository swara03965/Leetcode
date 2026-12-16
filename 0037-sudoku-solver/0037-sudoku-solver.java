class Solution {
    static boolean findEmptyCells(char[][] board,int[] emptyCell){
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(board[i][j] == '.'){
                    //store row of emptycell
                    emptyCell[0] = i;
                    //store col
                    emptyCell[1] = j;
                    return true;
                }
            }
        }
        //if no empty cell
        return false;
    }

    static boolean sudokuHelper(char[][] board){
        //Base case --> when all empty spaces are filled 
        int[] emptyCell = new int[2];
        if(!findEmptyCells(board,emptyCell) ){
            return true;
        }

        //if i found empty cell then 
        int rowIndex = emptyCell[0];
        int colIndex = emptyCell[1];

        for(int value = 1; value <= 9; value++){
            char charValue = (char)(value + '0');
            if(isSafeToPlace(board,charValue,rowIndex,colIndex)){
                //place 
                board[rowIndex][colIndex] = charValue;

                //Rest Recursion if solved
                if(sudokuHelper(board) == true){
                    return true;
                }
                //if not solve then backtrack by undo
                board[rowIndex][colIndex] = '.';
            }
        }
        return false;
    }


static boolean isSafeToPlace(char[][] board, char charValue, int rowIndex, int colIndex) {

    // R1: Check same row
    for(int col = 0; col < 9; col++) {
        if(board[rowIndex][col] == charValue) {
            return false;
        }
    }

    // R2: Check same column
    for(int row = 0; row < 9; row++) {
        if(board[row][colIndex] == charValue) {
            return false;
        }
    } 

    // R3: Check 3x3 sub-box
    int sr = (rowIndex / 3) * 3;
    int sc = (colIndex / 3) * 3;

    for(int i = sr; i < sr + 3; i++) {
        for(int j = sc; j < sc + 3; j++) {
            if(board[i][j] == charValue) {
                return false;
            }
        }
    }

    return true;
}

    public void solveSudoku(char[][] board) {
        sudokuHelper(board);
    }
}