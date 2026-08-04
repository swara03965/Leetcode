class Solution {
    public List<Integer> findMissingElements(int[] nums) {

        HashSet<Integer> set = new HashSet<>();
        int min = nums[0];
        int max = nums[0];
        
        for (int num : nums) {
            set.add(num);
            min = Math.min(min, num);
            max = Math.max(max, num);
        }
        
        int[] arr = new int[max + 1];
        for(int i : nums){
            arr[i]++;
        }

        List<Integer> ans = new ArrayList<>();
        for (int i = min; i <= max; i++) {
            if (!set.contains(i)) {
                ans.add(i);
        }
    }
    return ans;

    }
}