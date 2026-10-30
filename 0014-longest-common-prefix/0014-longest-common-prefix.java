class Solution {
    public String longestCommonPrefix(String[] strs) {
        
        //Assume that first string is a prefix itself
        String prefix = strs[0];

        //check for each and every string
        for(int i = 1; i < strs.length; i++){
            //check if first index of each string is matching
            while(strs[i].indexOf(prefix) != 0){
                //shorten the prefix
                //eg flower = flowe
                prefix = prefix.substring(0,prefix.length()-1);

                if(prefix.isEmpty()){
                    return "";
                }
            }
        }
        return prefix;
    }
}