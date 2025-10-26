import java.util.EmptyStackException;

public class StackLL {
    
    private ListNode top;
    private int length;

    public class ListNode{
        private int data;
        private ListNode next;

        public ListNode(int data){
            this.data = data;
            this.next = null;
        }

    }
    public StackLL(){
        top = null;
        length = 0;
    }
    public int length(){
        return length;
    }
    public void push(int data){
        ListNode temp = new ListNode(data);
        temp.next = top;
        top = temp;
        length++;
    }
    public boolean isEmpty(){
        return length==0;
    }
    public int pop(){
        if(isEmpty()){
            throw new EmptyStackException();
        }
        ListNode temp = top;
        top = top.next;
        temp.next = null;
        length--;
        return temp.data;
    }
    public int peek(){
        if(isEmpty()){
            throw new EmptyStackException();
        }
        return top.data;
    }
    public static void main(String[] args) {
        StackLL stack = new StackLL();

        stack.push(10);
        stack.push(20);
        stack.push(50);
        stack.push(70);

        stack.peek();

        int value = stack.pop();
        System.out.println(value);
    }

}
