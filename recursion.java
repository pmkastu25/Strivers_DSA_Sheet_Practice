import java.util.ArrayList;
import java.util.Arrays;

class recursion{
    public static void printNumbers(int num){
        if(num == 0){
            return;
        }
        System.out.print(num+" ");
        printNumbers(num-1);
    }

    public static void printName(int n, String name){
        if(n == 0){
            return;
        }

        System.out.println(name);
        printName(n-1, name);
    }

    public static void printNumbers1toN(int idx, int num){
        if(idx == num){
            return;
        }
        System.out.print(idx+" ");
        printNumbers1toN(idx+1, num);
    }

     public static void printNumbers1toNusingBacktrack(int idx, int num){
        if(idx < 1){
            return;
        }
        printNumbers1toNusingBacktrack(idx-1, num);
        System.out.print(idx + " "); //print after call to backtrack ...//similar logic to print from N to 1
    }

    // public static void printSumOfFirstN(int idx, int num, int sum){
    //     if(idx == num){
    //         sum += idx;
    //         System.out.print("Sum of First N numbers: "+ sum);
    //         return;
    //     }

    //     printSumOfFirstN(idx+1, num, sum+idx);
    // }

    //Functional Way
    public static int fact(int n){
        if(n == 0){
            return 1;
        }

        return n * fact(n-1);
    }

    // public static void reverseArray(int arr[], int idx){
    //     if(idx == 0){
    //         System.out.print(arr[idx]+" ");
    //         return;
    //     }
    //     System.out.print(arr[idx]+" ");
    //     reverseArray(arr, idx-1);
    // }

    public static void swap(int arr[], int l, int r){ //pass array by reference
        int temp = arr[l];
        arr[l] = arr[r];
        arr[r] = temp;
    }

    //Functional Way - two pointers
    public static void reverseArray(int arr[], int l, int r){
        if(l >= r){
            return;
        }
        swap(arr, l, r);
        reverseArray(arr, l+1, r-1);
    }

    //Functional Way - single pointers
    public static void reverseArray2(int arr[], int i, int n){
        if(i >= n/2){
            return;
        }
        swap(arr, i, n-i-1);
        reverseArray(arr, i+1, n);
    }

    public static boolean isPalindrome1(String st, int idx, StringBuilder revSt){
        if(idx == 0){
           revSt.append(st.charAt(idx));
           if(revSt.toString().equals(st)){
            return true;
           }
           return false;
        }
        return isPalindrome1(st, idx-1, revSt.append(st.charAt(idx)));
    }

    public static boolean isPalin(String s, int i, int n){
        if(i >= n/2){
            return true;
        }

        if(s.charAt(i) != s.charAt(n-i-1)){
            return false;
        }

        return isPalin(s, i+1, n);
    }

    //Parameterized way
    public static void sumofFirstN(int i, int sum){
        if(i < 1){
            System.out.println("Sum of first N numbers by Parameterized Way is: "+sum);
            return;
        }

        sumofFirstN(i-1, sum+i);
    }

    //functional way
    public static int sumofFirstN2(int n){
        if(n == 0){
            return 0;
        }

        return n + sumofFirstN2(n-1);
    }

    public static int fib(int n){
        if(n <= 1){
            return n;
        }
        
        return fib(n-1)+fib(n-2); //Always fib(n-1) will be called first and ended then fib(n-2) i.e next call occurs;
    }

     public static int digSum(int num){
        int sum = 0;
        while(num != 0){
            int ld = num % 10;
            sum += ld;
            num /= 10;
        }

        return sum;
    }

    public static int addDigits(int num) {
        //your code goes here
        if(num == 0){
            return 0;
        }

        int n = digSum(num);
        while(n >= 10){
            n = digSum(n);
        }

        return n;
    }

    public static void solve(ArrayList<Character> s, int idx, ArrayList<Character> res){
        if(idx == 0){
            res.add(s.get(idx));
            return;
        }

        res.add(s.get(idx));
        solve(s, idx-1, res);
    }

     public static ArrayList<Character> reverseString(ArrayList<Character> s) {
        //your code goes here
        // int left = 0;
        // int right = s.size()-1;

        // while(left < right){
        //     char temp = s.get(left);
        //     s.set(left, s.get(right));
        //     s.set(right ,temp);

        //     left++;
        //     right--;
        // }

        // return s;
        ArrayList<Character> res = new ArrayList<>();

        solve(s, s.size()-1, res);

        return res;
    }

    //Imp Recursion Problems
    public static void printAllSubsequences(int arr[], int idx, ArrayList<Integer> li){
        int n = arr.length;
        if(idx >= n){
            System.out.println(li);
            return;
        }

        //Take
        li.add(arr[idx]);
        printAllSubsequences(arr, idx+1, li);

        //Not Take
        li.remove(li.size()-1);
        printAllSubsequences(arr, idx+1, li);
    }

    public static void printAllSubseqSumEqualK(int idx, int arr[], ArrayList<Integer> li, int k, int sum){
        int n = arr.length;
        if(idx == n){
            if(sum == k){
                System.out.println(li);
            }
            return;
        }

        //Take
        li.add(arr[idx]);
        sum += arr[idx];
        printAllSubseqSumEqualK(idx+1, arr, li, k, sum);

        //Not take
        li.remove(li.size()-1);
        sum -= arr[idx];
        printAllSubseqSumEqualK(idx+1, arr, li, k, sum);
    }

     public static boolean printOneSubseqSumEqualK(int idx, int arr[], ArrayList<Integer> li, int k, int sum){
        int n = arr.length;
        if(idx == n){
            if(sum == k){
                System.out.println(li);
                return true;
            }
            return false;
        }

        //Take
        li.add(arr[idx]);
        sum += arr[idx];
    
        if(printOneSubseqSumEqualK(idx+1, arr, li, k, sum) == true){
            return true;
        };

        //Not take
        li.remove(li.size()-1);
        sum -= arr[idx];
        if(printOneSubseqSumEqualK(idx+1, arr, li, k, sum) == true){
            return true;
        };

        return false;
    }

    public static int countSubseqSumEqualK(int idx, int arr[], int k, int sum){
        int n = arr.length;
        if(idx == n){
            if(sum == k){
                // System.out.println(li);
                return 1;
            }
            return 0;
        }

        //Take
        // li.add(arr[idx]);
        sum += arr[idx];
        int take = countSubseqSumEqualK(idx+1, arr, k, sum);

        //Not take
        // li.remove(li.size()-1);
        sum -= arr[idx];
        int notTake = countSubseqSumEqualK(idx+1, arr, k, sum);

        return take + notTake;
    }

    public static ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
    public static void CombinationSum(int arr[], int n, int idx, int target, ArrayList<Integer> li){
        if(idx == n){
            if(target == 0){
                ans.add(new ArrayList<>(li));
            }
            return;
        }

        if(arr[idx] <= target){
            li.add(arr[idx]);
            CombinationSum(arr, n, idx, target-arr[idx], li); //pick
            li.remove(li.size()-1);
        }

        CombinationSum(arr, n, idx+1, target, li); //not pick
    }

    public static void CombiSum2(int arr[], int target, int idx, ArrayList<Integer> li, ArrayList<ArrayList<Integer>> ans){
        if(target == 0){
            ans.add(new ArrayList<>(li));
            if(idx == arr.length){
                System.out.println(ans);
            }
            return;
        }

        for(int i=idx; i<arr.length; i++){
            if(i > idx && arr[i] == arr[i-1]) continue; //skip dulicates in the same sequence //not pick 

            if(arr[i] > target){ break;}
        
            li.add(arr[i]);
            CombiSum2(arr, target-arr[i], i+1, li, ans); //pick
            li.remove(li.size()-1);
        }
    }

    public static ArrayList<Integer> li = new ArrayList<>();
    public static void subsetSum1(int arr[], int idx, int sum){
        if(idx == arr.length){
            li.add(sum);
            return;
        }

        //pick
        subsetSum1(arr, idx+1, sum+arr[idx]);
        //no need to backtrack

        //not pick
        subsetSum1(arr, idx+1, sum); 
    }

    public static ArrayList<ArrayList<Integer>> a = new ArrayList<>();
    public static void subsetSum2(int arr[], int idx, ArrayList<Integer> li){
        a.add(new ArrayList<>(li));
        for(int i=idx; i<arr.length; i++){
            if(i != idx && arr[i] == arr[i-1]) continue; //skip

            li.add(arr[i]);
            subsetSum2(arr, i+1, li); //pick
            li.remove(li.size()-1);
        }
    }

    public static ArrayList<ArrayList<Integer>> pa = new ArrayList<>(); //use HashSet<List> to store unique permutations
    public static void permutations(int arr[], int map[], ArrayList<Integer> li){
        if(li.size() == arr.length){ //base condition depends on ds than its idx;
            pa.add(new ArrayList<>(li));
            return;
        }

        for(int i=0; i<arr.length; i++){
            if(map[i] != 1){ //if idx is not visited or taken
                map[i] = 1;
                li.add(arr[i]);
                permutations(arr, map, li); //take next index
                map[i] = 0;
                li.remove(li.size()-1);
            }
        }
    }
    public static void main(String[] args){
        System.out.println("\nPrinting numbers N to 1: ");
        printNumbers(10);

        System.out.println("\nPrinting name n times: ");

        printName(5, "name");

        System.out.println("\nPrinting numbers 1 to N: ");

        printNumbers1toN(1, 6);

        System.out.println("\nPrinting numbers 1 to N using Backtracking: ");

        printNumbers1toNusingBacktrack(6, 6);

        System.out.println();

        System.out.println("\nFactorial of a number is: "+ fact(5));

        System.out.println("Reverse of the array using two pointers is: ");
        int arr[] = {1,2,6,7};
        reverseArray(arr, 0, arr.length-1);
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }

        System.out.println();

        System.out.println("Reverse of the array using single pointer is: ");
        int arr1[] = {1,5,8,9};
        reverseArray(arr1, 0, arr1.length-1);
        for(int i=0; i<arr1.length; i++){
            System.out.print(arr1[i]+" ");
        }

        System.out.println();

        String st = "radar";
        String st1 = "soap";
        System.out.println(st+" is Palindrome or not?: "+ isPalindrome1(st, st.length()-1, new StringBuilder("")));
        System.out.println(st1+ " is Palindrome or not?: "+ isPalindrome1(st1, st1.length()-1, new StringBuilder("")));

        System.out.println(st+" is Palindrome or not (using functional Way)?: "+ isPalin(st, 0, st.length()));
        System.out.println(st1+ " is Palindrome or not (using functional Way)?: "+ isPalin(st1, 0, st1.length()));

        // System.out.println("Sum of First N numbers: ");

        // printSumOfFirstN(1, 6, 0);

         //Parameterized Way
        sumofFirstN(6, 0);

        System.out.println("Sum of first N numbers by Functional Way: "+sumofFirstN2(6));

        int f = 5;
        System.out.println("\n"+f+"th Fibonacci of number is: "+ fib(f));

        System.out.println("\nSum of Digits of a given number: "+ addDigits(529));

        ArrayList<Character> s = new ArrayList<>();
        s.add('h');
        s.add('e');
        s.add('l');
        s.add('l');
        s.add('o');
        System.out.println(reverseString(s));

        //Imp Recursion
        System.out.println("Printing All Subsequences(following the order of Array) of the Array: ");
        int rec[] = {3,1,2};
        printAllSubsequences(rec, 0, new ArrayList<>());

        System.out.println("Printing All Subsequences whose sum is equal to k (following the order of Array) of the Array: ");
        int seq[] = {1,2,1};
        printAllSubseqSumEqualK(0, seq, new ArrayList<>(), 2, 0);

        System.out.println("Printing Any One Subsequence whose sum is equal to k (following the order of Array) of the Array: ");
        System.out.println(printOneSubseqSumEqualK(0, seq, new ArrayList<>(), 2, 0));

        System.out.println("Count of Subsequences whose sum is equal to k (following the order of Array) of the Array: ");
        System.out.println(countSubseqSumEqualK(0, seq, 2, 0));

        int candidates[] = {2,3,6,7};
        CombinationSum(candidates, candidates.length, 0, 7, new ArrayList<>());
        System.out.println(ans);

        System.out.println();
        int cand[] = {1,1,1,2,2};
        CombiSum2(cand, 4, 0, new ArrayList<>(), new ArrayList<>());

        int sub[] = {3,1,2};
        subsetSum1(sub, 0, 0);
        System.out.println(li);

        int ss2[] = {1,2,2};
        Arrays.sort(ss2);
        subsetSum2(ss2, 0, new ArrayList<>());
        System.out.println(a);

        int per[] = {1,2,3};
        permutations(per, new int[per.length], new ArrayList<>());
        System.out.println(pa);
    }
}