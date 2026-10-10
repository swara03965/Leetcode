class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int max = 0;
        int rowIndex = 0;

        //Iterate through cols
        for (int i = 0; i < mat.length; i++) {
            int Onescount = 0;
 
        //Iterate through rows and find ones
            for (int j : mat[i]) {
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