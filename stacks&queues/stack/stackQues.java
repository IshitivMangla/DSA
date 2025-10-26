import java.util.Stack;

public class stackQues {

    public static String reverseString(String str){
        Stack<Character> stack = new Stack<Character>();
        char[] chars = str.toCharArray();
        for(char c : chars){
            stack.push(c);
        }
        for(int i=0; i<str.length(); i++){
            chars[i] = stack.pop();
        }
        return new String(chars); 
    }

    public static int[] nextGreaterElement(int[] arr){
        int[] result = new int[arr.length];
        Stack<Integer> stack = new Stack<Integer>();

        for(int i = arr.length-1; i>=0; i--){
            if(!stack.empty()){
                while (!stack.empty() && stack.peek() <= arr[i]) {
                    stack.pop();
                }
            }
            if(stack.empty()){
                result[i] = -1;
            }
            else{
                result[i] = stack.peek();
            }
            stack.push(arr[i]);
        }
        return result;
    }

    public static void display(int[] arr){
        for(int i: arr){
            System.out.print(i+" ");
        }
    }

    public static void main(String[] args) {

        // Stack<Character> stack = new Stack<Character>();
        String str = "Hello World";

        String revString = reverseString(str);
        System.out.println(revString);

        int[] arr = {10, 3, 56, 6, 7, 89, 9, 93, 7, 32, 6, 76, 78, 9};
        int[] reverseArr = nextGreaterElement(arr);
        // System.out.println(reverseArr);
        display(reverseArr);
    }
}
