public class dynamicProgramming {
    //Recursion
    public static int fib(int n){
        if(n <= 1){
            return n;
        }

        return fib(n-1) + fib(n-2);
    }

    //Memoization
    public static int dp[];
    public static int fib2(int n){
        if(n <= 1){
            return dp[n] = n;
        }

        if(dp[n] != -1){
            return dp[n];
        }

        return dp[n] = fib2(n-1) + fib2(n-2);
    }
    public static void main(String args[]){
        //Recursion 
        System.out.println(fib(5));

        //Memoization
        int n = 5;
        dp = new int[n+1];
        for(int i=0; i<dp.length; i++){
            dp[i] = -1;
        }
    
        System.out.println(fib2(5));


    }
}
