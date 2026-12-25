class Solution {
    public int findLHS(int[] nums) {
        //two pointer approach
        Arrays.sort(nums);

        // int left = 0;
        // int right = 0;
        // int maxLength = 0;

        // while(right < nums.length){
        
        //     if(nums[right] - nums[left] > 1){
        //         left++;
        //     }
        //     else{
        //         if(nums[right] - nums[left] == 1){
        //         maxLength = Math.max(maxLength, right - left + 1);
        //     }
        //         right++;
        //     }

        // }
        // return maxLength;

        //hashmap

        HashMap<Integer,Integer> map = new HashMap<>();

        //calculate freq
        for(int num : nums){
            map.put(num,map.getOrDefault(num,0) + 1);
        }

        int maxLength = 0;

        for(int num : map.keySet()){
            if(map.containsKey(num + 1)){
                int length = map.get(num) + map.get(num + 1);
                maxLength = Math.max(maxLength,length);
            }
        }
        return maxLength;
    }
}