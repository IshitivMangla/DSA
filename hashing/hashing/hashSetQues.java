import java.util.HashSet;

public class hashSetQues {

    public int largestConsecutiveNums(int[] nums){
        HashSet<Integer> st = new HashSet<>();
        for (int num : nums) {
            st.add(num);
        }
        for (Integer num : st) {
            if (!st.contains(num-1)) {
                
            }
        }
    }
    public static void main(String[] args) {
        

    }
}
