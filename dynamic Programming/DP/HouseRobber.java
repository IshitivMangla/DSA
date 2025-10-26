import java.util.Arrays;

public class HouseRobber {

    static int rob(int[] arr){
        int n = arr.length;
        int[] memo = new int[n+1];
        Arrays.fill(memo, -1);
        return rob(arr, n, memo);
    }
    static int rob(int[] arr, int index, int[] memo){
        if (index==1) {
            memo[index] = arr[0];
            return arr[0];
        }
        if (index == 0) {
            memo[index] = 0;
            return 0;
        }
        if (memo[index] != -1) {
            return memo[index];
        }
        int rob = arr[index-1] + rob(arr, index-2, memo);
        int skip = 0 + rob(arr, index-1, memo);

        int result = Math.max(rob, skip);
        memo[index] = result;
        return result;
    }

    public static void main(String[] args) {
        
    }
}
