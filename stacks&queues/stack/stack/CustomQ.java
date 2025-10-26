public class CustomQ {
    protected int[] data;
    private static final int DEFAULT_SIZE = 10;

    int end = -1;

    public CustomQ(){
        this(DEFAULT_SIZE);
    }
    public CustomQ(int size){
        this.data = new int[size];
    }
    public boolean isFull(){
        return end == data.length-1;
    }
    public boolean isEmpty(){
        return end == -1;
    }

    public boolean insert(int item){
        if (isFull()) {
            return false;
        }
        data[end++] = item;
        return true;
    }

    public int remove() throws Exception{
        if (isEmpty()) {
            throw new Exception("Queue is Empty");
        }
        int removed = data[0];
        for(int i=1; i<end+1; i++){
            data[i-1] = data[i];
        }
        end--;
        return removed;
    }

    public int front() throws Exception{
        if (isEmpty()) {
            throw new Exception("Queue is Empty");
        }
        return data[0];
    }

    public void display(){
        for (int i : data) {
            System.out.print(i+" ");
        }
        System.out.println(0);
    }

}