class Solution {
    public boolean checkPerfectNumber(int num) {
    int sum = 1;

    if(num<=1){
            return false;
        }

    for(int i = 2; i <= num/i; i++){
        if(num % i == 0){
            sum += i;

        int divisor = num / i;

        if (divisor != i) {
                sum += divisor;
            }
        }
    }
    return sum == num;
}
}