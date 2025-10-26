import java.util.Stack;

public class largestRect {

    public static int largestRectArea(int[] arr){
        Stack<Integer> stack = new Stack<>();
        int n = arr.length;
        for(int i = 0; i<n; i++){
            int area = 0;
            for(int j = 0; j<n; j++){
                if (arr[i] <= arr[j]) {
                    area += arr[i];
                }
                else{
                    break;
                }
            }
            if(area>stack.peek() || stack.isEmpty()){
                stack.push(area);
            }
        }
        return stack.peek();
    }
    public static void main(String[] args) {
        int[] arr = {2,1,5,6,2,3};
        int maxArea = largestRectArea(arr);
        System.out.println(maxArea);
    }
}
