import java.util.HashMap;

public class Sumsquare {

    public static int summingSquare(int n){
        return summingSquare(n, new HashMap<>());
    }

    public static int summingSquare(int n, HashMap<Integer, Integer> memo){
        if(n==0){
            return 0;
        }
        if (memo.containsKey(n)) {
            return memo.get(n);
        }
        int minSquare = Integer.MIN_VALUE;
        for (int i = 0; i <= Math.sqrt(n); i++) {
            int square = i*i;
            int numSquare = 1 + summingSquare(n-square, memo);
            if (numSquare < minSquare) {
                minSquare = numSquare;
            }
        }
        memo.put(n, minSquare);
        return minSquare;
    }

    public static void main(String[] args) {
        
    }
       
}
