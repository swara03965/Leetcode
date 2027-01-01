class Solution {
    public List<Integer> majorityElement(int[] nums) {

        int candidate1 = 0;
        int candidate2 = 0;

        int count1 = 0;
        int count2 = 0;

        // First traversal: Find potential candidates
        for (int num : nums) {

            if (candidate1 == num) {
                count1++;
            }
            else if (candidate2 == num) {
                count2++;
            }
            else if (count1 == 0) {
                candidate1 = num;
                count1 = 1;
            }
            else if (count2 == 0) {
                candidate2 = num;
                count2 = 1;
            }
            else {
                count1--;
                count2--;
            }
        }

        // Second traversal: Calculate actual frequencies
        List<Integer> result = new ArrayList<>();

        int freq1 = 0;
        int freq2 = 0;

        for (int num : nums) {

            if (num == candidate1) {
                freq1++;
            }
            else if (num == candidate2) {
                freq2++;
            }
        }

        // Verify candidates
        if (freq1 > nums.length / 3) {
            result.add(candidate1);
        }

        if (freq2 > nums.length / 3) {
            result.add(candidate2);
        }

        return result;
    }
}