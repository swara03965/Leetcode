class Solution {
    public int shipWithinDays(int[] weights, int days) {

        int low = 0;

        // Find the biggest package
        for (int weight : weights) {
            low = Math.max(low, weight);
        }

        // Find total weight
        int high = 0;

        for (int weight : weights) {
            high += weight;
        }

        int ans = high;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            // Calculate how many days are needed
            int currentWeight = 0;
            int requiredDays = 1;

            for (int weight : weights) {

                if (currentWeight + weight <= mid) {
                    currentWeight += weight;
                } 
                else {
                    requiredDays++;
                    currentWeight = weight;
                }
            }

            // If we can ship within given days
            if (requiredDays <= days) {
                ans = mid;
                high = mid - 1;
            } 
            else {
                low = mid + 1;
            }
        }
        return ans;
    }
}