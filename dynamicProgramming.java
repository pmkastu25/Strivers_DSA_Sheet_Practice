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

    public static int dp1[];
    public static int fib3(int n){
        dp1[0] = 0;
        dp1[1] = 1;

        for(int i=2; i<dp1.length; i++){
            dp1[i] = dp1[i-1] + dp1[i-2];
        }

        return dp1[n];
    }

    //Space-Optimized O(N)
    public static int fibSpaceOptimized(int n){
        int prev2 = 0;
        int prev = 1;

        for(int i=2; i<=n; i++){
            int curr_i = prev2 + prev;
            prev2 = prev;
            prev = curr_i;
        }

        return prev;
    }
    public static void main(String args[]){
        //Recursion - Fibonacci 
        System.out.println(fib(5));

        //Memoization - Fibonacci + Climbing Stairs
        int n = 5;
        dp = new int[n+1];
        for(int i=0; i<dp.length; i++){
            dp[i] = -1;
        }
    
        System.out.println(fib2(5));

        //By Tabulation - Fibonacci + Climbing Stairs
        int m = 5;
        dp1 = new int[m+1];
    
        System.out.println(fib3(5));
        for(int i=0; i<dp1.length; i++){
            System.out.print(dp1[i]+" ");
        }

        System.out.println();
        //Space Optimized - Fibonacci + Climbing Stairs
        System.out.println(fibSpaceOptimized(5));

        System.out.println("--------------------------------------------------------------------------------------------");
    }
}
