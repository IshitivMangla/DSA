import java.util.HashMap;
import java.util.List;

public class DynamicProgramming {

    public static boolean sumPossible(int amount, List<Integer> nums){
        return sumPossible(amount, nums, new HashMap<>());
    }

    public static boolean sumPossible(int amount, List<Integer> nums, HashMap<Integer, Boolean> memo){
        if (amount==0) {
            return true;
        }
        if (amount<0) {
            return false;
        }
        if (memo.containsKey(amount)) {
            return memo.get(amount);
        }
        for (int num : nums) {
            int subAmount = amount-num;
            if(sumPossible(subAmount, nums, memo)){
                memo.put(amount, true);
                return true;
            }
        }
        memo.put(amount, false);
        return false;
    }

    public static int minChange(int amount, int[] coins, HashMap<Integer, Integer> memo){
        if (amount==0) {
            return 0;
        }
        if (amount<0) {
            return -1;
        }
        if (memo.containsKey(amount)) {
            return memo.get(amount);
        }
        int minCoins = -1;
        for (int coin : coins) {
            int subAmount = amount-coin;
            int subCoins = minChange(subAmount, coins, memo);
            if (subCoins!=-1) {
                int numCoins = subCoins+1;
                if (numCoins<minCoins || minCoins == -1) {
                    minCoins = numCoins;
                }
            }
        }
        memo.put(amount, minCoins);
        return minCoins;
    }

    public static void main(String[] args) {
        
    }
}
