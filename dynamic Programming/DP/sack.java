public class sack {
    
    static int knapSack(int capacity, int[] val, int[] wt){
        int n = val.length;
        int dp[][] = new int[n][capacity+1];
        for (int i = 0; i < dp.length; i++) {
            for (int j = 0; j < dp.length; j++) {
                dp[i][j] = -1;
            }
        }
        return helper(capacity, val, wt, n-1, dp);
    }
    static int helper(int capacity, int[] val, int[] wt, int index, int dp[][]){
        if (capacity <= 0) {
            dp[index][capacity] = 0;
            return 0;
        }
        if (index==0) {
            if (wt[index] <= capacity) {
                dp[index][capacity] = val[index];
                return val[index];
            }
            else {
                dp[index][capacity] = 0;
                return 0;
            }
        }
        if (dp[index][capacity] != -1) {
            return dp[index][capacity];
        }
        
        int pick = 0;
        if(wt[index] <= capacity){
            pick = val[index] +  helper(capacity-wt[index], val, wt, index-1, dp);
        }
        int noPick = helper(capacity, val, wt, index-1, dp);
        dp[index][capacity] =  Math.max(pick, noPick);
        return dp[index][capacity];
        
    }
    public static void main(String[] args) {
        
    }
}
