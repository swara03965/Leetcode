class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int max = -1;
        int rowIndex = 0;

        //Iterate through cols
        for (int i = 0; i < mat.length; i++) {
            int Onescount = 0;
 
        //Iterate through rows and find ones
            for (int j = 0; j < mat[i].length; j++) {
                if (mat[i][j] == 1) {
                    Onescount++;
                }
            }

            if (Onescount > max) {
                max = Onescount;
                rowIndex = i;
            }
        }

        return new int[]{rowIndex, max};
    }
}