class Solution {
    public String removeOccurrences(String s, String part) {
        while(s.contains(part)){

            //Find index of part present in string
            int index = s.indexOf(part);

            //create a new string after removing part from the string by merging left and right part
            s = s.substring(0,index) + s.substring(index+part.length());
        }
        return s;
    }
}