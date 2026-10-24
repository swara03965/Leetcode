class Solution {
    public boolean isPalindrome(String s) {
        int start = 0;
        int end = s.length()-1;

        while(start<=end){
            //To check alphanumeric characters on left,skip them
            if(!Character.isLetterOrDigit(s.charAt(start)) ){
                start++;
                continue;
            }
 
            //To check alphanumeric characters on right,skip them
            if(!Character.isLetterOrDigit(s.charAt(end)) ){
                end--;
                continue;
            }
            
            //To check if both are in lowercase and if not convert them 
            if(Character.toLowerCase(s.charAt(start)) != Character.toLowerCase(s.charAt(end))){
                return false;
            }

            //All done move both pointers
            start++;
            end--;
        }
        return true;
    }
}