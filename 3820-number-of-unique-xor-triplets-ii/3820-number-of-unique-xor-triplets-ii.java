class Solution {
    public int uniqueXorTriplets(int[] nums) {

        boolean[] present = new boolean[2048];

        // numbers that exist
        for (int num : nums) {
            present[num] = true;
        }

        // XOR of 2 numbers
        boolean[] two = new boolean[2048];

        for (int i = 0; i < 2048; i++) {
            if (present[i]) {
                for (int j = 0; j < 2048; j++) {
                    if (present[j]) {
                        two[i ^ j] = true;
                    }
                }
            }
        }


        // XOR of 3 numbers
        boolean[] three = new boolean[2048];

        for (int i = 0; i < 2048; i++) {
            if (two[i]) {
                for (int j = 0; j < 2048; j++) {
                    if (present[j]) {
                        three[i ^ j] = true;
                    }
                }
            }
        }


        int ans = 0;

        for (boolean x : three) {
            if (x) {
                ans++;
            }
        }

        return ans;
    }
}
