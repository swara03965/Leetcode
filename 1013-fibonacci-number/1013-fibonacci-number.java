class Solution {
    public int fib(int n) {
       //Base Case
    //    if(n==0){
    //     return 0;
    //    }
    //    else if(n==1){
    //     return 1;
    //    }

    //    //Recusrive relation
    //    int ans = fib(n-1) + fib(n-2);
    //    return ans;

        if (n <= 1) {
            return n;
        }

        int a = 0;
        int b = 1;

        for (int i = 2; i <= n; i++) {
            int c = a + b;
            a = b;
            b = c;
        }

        return b;
    }
}