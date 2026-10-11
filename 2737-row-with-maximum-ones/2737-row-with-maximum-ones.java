class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int max = 0;
        int rowIndex = 0;

        //Iterate through rows
        for (int i = 0; i < mat.length; i++) {
            int Onescount = 0;
 
        //Iterate through elements in each rows rows
            for (int j : mat[i]) {
                // Count ones in the current row
                Onescount += j;
                
            }

            if (Onescount > max) {
                max = Onescount;
                rowIndex = i;
            }
        }

        return new int[]{rowIndex, max};
    }
}