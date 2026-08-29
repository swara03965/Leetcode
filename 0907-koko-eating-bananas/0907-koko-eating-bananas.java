class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int low = 1;
        int high = 0;

        // Find biggest pile
        for (int pile : piles) {
            high = Math.max(high, pile);
        }

        while (low <= high) {

            int k = (low + high) / 2;

            long hours = 0;

            // Calculate total hours
            for (int pile : piles) {
                hours += (pile + (long) k - 1) / k;
            }

            if (hours <= h) {
                // k works, try smaller
                high = k - 1;
            } else {
                // k is too slow, try bigger
                low = k + 1;
            }
        }

        return low;
    }
}