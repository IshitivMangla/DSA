import java.util.Stack;

public class JavaQues {

    static int[] removeConsecutiveSubsequencs(int[] arr){
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < n; i++) {
            if (st.size()==0 || arr[i] != st.peek()) {
                st.push(arr[i]);
            }
            if (st.peek()==arr[i]) {
                if (arr[i] != arr[i+1]) {
                    st.pop();
                }
            }
        }
        int[] ans = new int[st.size()];
        for(int i = ans.length-1; i>=0; i--){
            ans[i] = st.pop();
        }
        return ans;
    }

    static void nextGreaterElement(int[] arr){
        int n = arr.length;
        int[] result = new int[n];
        Stack<Integer> st = new Stack<>();
        for (int i = n-1; i >= 0; i--) {
            while (arr[i] > st.peek() && st.isEmpty()) {
                st.pop();
            }
            if (st.isEmpty()) result[i] = -1;
            else result[i] = st.peek();
            st.push(arr[i]);
        }
    }
    public static void main(String[] args) {
        
    }
}
