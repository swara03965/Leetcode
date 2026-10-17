class Solution {
    public int maxFreqSum(String s) {
        int freq[]=new int[26];

        int vowmax=0,conmax=0; 

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
                freq[ch-'a']++;  
        }
        for(int j=0;j<freq.length;j++){
            if(j==0||j==4||j==8||j==14||j==20){
                vowmax=Math.max(vowmax,freq[j]);
        }
        else{
                conmax=Math.max(conmax,freq[j]);   
        } 
    }
         return vowmax+conmax;       
    }
}