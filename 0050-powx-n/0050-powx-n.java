class Solution {

    public double myPow(double x, int n) {
        //int range is smaller
        long N = n;
        if(N<0){
            //it negtate -ve exponent to +ve by taking reciprocal of the base
            N=-N;
            return 1.0 / power(x, N);
        }
        //calls recursive func
        return power(x,N);
    }

    double power(double x,long n){
        //Base case 
        if(n==0){
            return 1.0;
        }

        //Processing
        double half = power(x,n/2);

        if(n % 2 == 0){
            //Even
            return half*half;
        }
        else{
            //odd
            return half*half*x;
        }
    }
}