class Solution {
    public int duplicateNumbersXOR(int[] nums) {
        
        HashSet<Integer> seen = new HashSet<>();
        int ans = 0;

        for(int n : nums) {

            if(seen.contains(n)) {
                ans = ans ^ n;
            }
            else {
                seen.add(n);
            }
        }

        return ans;
    }
}