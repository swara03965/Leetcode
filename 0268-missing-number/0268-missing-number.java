class Solution {
    public int missingNumber(int[] nums) {
        int XorSum = 0;

    //Xor with all the elements in an array
        for(int num:nums){
            XorSum = XorSum ^ num;
        }

    //Xor with all the elements in given range
        for(int i = 0; i<= nums.length; i++){
            XorSum = XorSum ^ i;
        }

        return XorSum;
    }
}