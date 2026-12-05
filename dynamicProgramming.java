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

    //Frog Jumps
    //Recursion
    public static int frogJumps(int arr[], int idx){
        if(idx == 0){
            return 0;
        }

        int left = frogJumps(arr, idx-1) + Math.abs(arr[idx] - arr[idx-1]);
        int right = Integer.MAX_VALUE;
        if(idx > 1){
            right = frogJumps(arr, idx-2) + Math.abs(arr[idx] - arr[idx-2]);
        }

        return Math.min(left, right);
    }

    //Memoization
    public static int fdp[];
    public static int frogJumpsMem(int arr[], int idx){
        if(idx == 0){
            return fdp[idx] = 0;
        }

        if(fdp[idx] != -1){
            return fdp[idx];
        }

        int left = frogJumpsMem(arr, idx-1) + Math.abs(arr[idx] - arr[idx-1]);
        int right = Integer.MAX_VALUE;
        if(idx > 1){
            right = frogJumpsMem(arr, idx-2) + Math.abs(arr[idx] - arr[idx-2]);;
        }

        return fdp[idx] = Math.min(left, right);
    }

    //Tabulation
    public static int frogJumpsTab(int arr[]){
        int n = arr.length;
        int d[] = new int[n+1];

        d[0] = 0;
        for(int i=1; i<n; i++){
            int left = d[i-1] + Math.abs(arr[i] - arr[i-1]);
            int right = Integer.MAX_VALUE;
            if(i > 1){
                right =  d[i-2] + Math.abs(arr[i] - arr[i-2]);
            }
            d[i] = Math.min(left, right);
        }

        return d[n-1]; //zero based indexing that why n-1
    }

     //Space Optimized
    public static int frogJumpsSpaceOp(int arr[]){
        int n = arr.length;
        int prev = 0; //dp[i-1]
        int prev2 = 0; //dp[i-2]

        for(int i=1; i<n; i++){
            int left =prev + Math.abs(arr[i] - arr[i-1]);
            int right = Integer.MAX_VALUE;
            if(i > 1){
                right =  prev2 + Math.abs(arr[i] - arr[i-2]);
            }
        
            int curr_i = Math.min(left, right);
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

        //Frog Jumps
        //Recursion
        int frog[] = {30, 10, 60, 10, 60, 50};
        System.out.println("Minimum Cost Required to do the Jump: "+frogJumps(frog, frog.length-1));

        //Memoization
        int f = frog.length-1;
        fdp = new int[f+1];
        for(int i=0; i<fdp.length; i++){
            fdp[i] = -1;
        }
        System.out.println("Minimum Cost Required to do the Jump(Memoization): "+frogJumpsMem(frog, f));

        //Tabulation
         System.out.println("Minimum Cost Required to do the Jump(Tabulation): "+frogJumpsTab(frog));

        //Space Optimization
         System.out.println("Minimum Cost Required to do the Jump(Space Optimization): "+frogJumpsSpaceOp(frog));

        System.out.println("--------------------------------------------------------------------------------------------");

    }
}
