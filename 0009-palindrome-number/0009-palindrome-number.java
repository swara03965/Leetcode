class Solution {
    public boolean isPalindrome(int x) {
       if(x < 0) {
            return false;
        }

        int original = x;
        int reverse = 0;

        while (x > 0) {
            int digit = x % 10; //finds last no
            reverse = reverse * 10 + digit;
            x /= 10; //removes last no
        }

        return original == reverse;
    }
}