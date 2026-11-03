import java.util.*;

class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {

    Set<Integer> ans = new HashSet<>();

        for(int i=0; i<nums1.length; i++){
            for(int j=0; j<nums2.length; j++){
                if(nums1[i] == nums2[j]){
                    ans.add(nums1[i]);
                }
            }
        }
        int[] result = new int[ans.size()];

        int k = 0;
        for(int num : ans) {
        result[k] = num;
        k++;
        }
           

        return result;
        // Set<Integer> set = new HashSet<>();
        // Set<Integer> ans = new HashSet<>();

        // for (int num : nums1) {
        //     set.add(num);
        // }

        // for (int num : nums2) {
        //     if (set.contains(num)) {
        //         ans.add(num);
        //     }
        // }

        // int[] result = new int[ans.size()];
        // int i = 0;

        // for (int num : ans) {
        //     result[i++] = num;
        // }

        // return result;
    }
}