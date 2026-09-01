import java.util.Arrays;

class Solution {

    public int maxDistance(int[] position, int m) {

        Arrays.sort(position);

        int s = 1;
        int end = position[position.length - 1] - position[0];

        int ans = -1;

        while (s <= end) {

            int mid = s + (end - s) / 2;

            if (isValidAns(position, m, mid)) {
                ans = mid;
                s = mid + 1;
            } 
            else {
                end = mid - 1;
            }
        }

        return ans;
    }

    static boolean isValidAns(int[] position, int m, int mid) {

        int BallCount = 1;
        int LastPos = position[0];

        for (int i = 1; i < position.length; i++) {

            if (position[i] - LastPos >= mid) {

                BallCount++;
                LastPos = position[i];
            }

            if (BallCount == m) {
                return true;
            }
        }

        return false;
    }
}