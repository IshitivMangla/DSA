public class CustomStack {
    
    protected int[] data;
    private static final int DEFAULT_SIZE = 10;

    int ptr = -1;

    public CustomStack(){
        this(DEFAULT_SIZE);
    }
    public CustomStack(int size){
        this.data = new int[size];
    }
    public boolean isFull(){
        return ptr == data.length-1;
    }
    public boolean isEmpty(){
        return ptr == -1;
    }
    public boolean push(int item){
        if (isFull()) {
            return false;
        }
        ptr++;
        data[ptr] = item;
        return true;
    }
    public int pop() throws Exception{
        if (isEmpty()) {
            throw new Exception("Cannont pop from empty Stack");
        }
        // int removed = data[ptr];
        // ptr--;
        // return removed;
        return data[ptr--];
    }
    public int peek() throws Exception{
        if (isEmpty()) {
            throw new Exception("Stack is Empty");
        }
        return data[ptr];
    }
}
