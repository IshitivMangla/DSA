import java.util.Stack;

public class QueueUsingStack {

    private Stack<Integer> stack;
    private Stack<Integer> stackTemp;

    public QueueUsingStack(){
        stack = new Stack<>();
        stackTemp = new Stack<>();
    }
    public void push(int item){
        stack.push(item);
    }
    
    public int pop(){
        while (!stack.empty()) {
            stackTemp.add(stack.pop());
        }
        int data = stackTemp.pop();
        while (!stackTemp.empty()) {
            stack.add(stack.pop());
        }
        return data;
    }
    public int peek(){
        while (!stack.empty()) {
            stackTemp.add(stack.pop());
        }
        int data = stackTemp.peek();
        while (!stackTemp.empty()) {
            stack.add(stack.pop());
        }
        return data;
    }

    public static void main(String[] args) {
        
    }
}