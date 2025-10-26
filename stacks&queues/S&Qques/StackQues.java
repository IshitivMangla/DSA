import java.util.Arrays;
import java.util.Stack;

public class StackQues {
    
    public static int gameOfStacks(int max, int[] a, int[] b){
        return gameOfStacks(max, a, b, 0, 0)-1; 
        // subtracing 1 from answer as we are exiting the below function when sum is greater than max
    }
    private static int gameOfStacks(int max, int[] a, int[] b, int sum, int count){
        if(sum>max){
            return count;
        }
        if (a.length==0 || b.length == 0) {
            return count;
        }
        int ans1 = gameOfStacks(max, Arrays.copyOfRange(a, 1, a.length), b, sum+a[0], count+1);
        int ans2 = gameOfStacks(max, a, Arrays.copyOfRange(b, 1, b.length), sum+b[0], count+1);

        return Math.max(ans1, ans2);
    }

    public static boolean validParentheses(String str){
        Stack<Character> stack = new Stack<>();
        for (Character c : str.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            }
            else{
                if (c == ')') {
                    if (stack.pop() != '(' || stack.isEmpty()) {
                        return false;
                    }
                }
                if (c == '}') {
                    if (stack.pop() != '{' || stack.isEmpty()) {
                        return false;
                    }
                }
                if (c == ']') {
                    if (stack.pop() != '[' || stack.isEmpty()) {
                        return false;
                    }
                }
            }
        }
        return stack.isEmpty();
    }
    
    public static void main(String[] args) {
        
    }
}
