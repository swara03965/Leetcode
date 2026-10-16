class Solution {
    public int maxFrequencyElements(int[] nums) {
        HashMap<Integer,Integer> Freq = new HashMap<>();

        // find the freq of each number
        for(int num : nums){
            Freq.put(num,Freq.getOrDefault(num,0)+1);
        }

        // find max freq
        int maxFreq = -1;
        int maxFreqkey  = -1;
        for(int key:Freq.keySet()){
            int currentkey = key;
            int currentFreq = Freq.get(key);
            if(currentFreq > maxFreq){
                maxFreq = currentFreq;
                maxFreqkey = key;
            }
        }

        int ans = 0;
        for (int count : Freq.values()) {
            if (count == maxFreq) {
                ans += count;
            }
        }

        return ans;
    }
}
