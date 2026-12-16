class Solution {
    public long dividePlayers(int[] skill) {
        int n = skill.length;

       //calculate total sum 
       int totalSum = 0;
       for(int i = 0; i < n; i++){
        totalSum += skill[i];
       }

       //calculate target sum
       int targetSum = totalSum / (n/2);

       //sort the array
       Arrays.sort(skill);


       //intalize the pointers
       int left = 0;
       int right = n-1;
       int chemistry = 0;
       long total = 0;

       if(totalSum % (n / 2) != 0) return -1;

       while(left < right){
        if(skill[left] + skill[right] == targetSum){
            chemistry = skill[left] * skill[right];
            total += chemistry;
        }
        else{
            return -1;
        }

        left++;
        right--;
       }
       return total;
    }
}