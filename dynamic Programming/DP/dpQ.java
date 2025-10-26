import java.util.HashMap;

public class dpQ {

    // static long fib(int n){
    //     if (n==1||n==0) {
    //         return 1;
    //     }
    //     long prev1 = 1;
    //     long prev2 = 1;
    //     for (int i = 2; i <= n; i++) {
    //         long current = prev1+prev2;
    //         prev2 = prev1;
    //         prev1 = current;
    //     }
    //     return prev1;
    // }

    static long fib(int n){
        return fib(n, new HashMap<>());
    }

    static long fib(int n, HashMap<Integer, Long> memo){
        if(n==0||n==1) return 1;
        
        if(memo.containsKey(n)) return memo.get(n);

        long result =  fib(n-1, memo)+fib(n-2, memo);
        memo.put(n, result);
        return result;
    }

    static int tribonachi(int n, HashMap<Integer, Integer> memo){
        if(n==0||n==1) return 0;
        if(n==2) return 1;

        if(memo.containsKey(n)) return memo.get(n);

        int result =  tribonachi(n-1, memo) + tribonachi(n-2, memo) + tribonachi(n-3, memo);
        memo.put(n, result);
        return result;
    }

    public static void main(String[] args) {
        System.out.println(fib(10));
    }
}