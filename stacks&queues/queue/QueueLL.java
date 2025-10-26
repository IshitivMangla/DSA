public class QueueLL {

    private ListNode front;
    private ListNode rear;
    private int length;

    public class ListNode{
        private int data;
        private ListNode next;

        public ListNode(int data){
            this.data = data;
            this.next = null;
        }
    }
    public QueueLL(){
        this.front = null;
        this.rear = null;
        this.length = 0;
    }
    public void print(){
        if(isEmpty()){
            return;
        }
        ListNode current = front;
        while(current!=null){
            System.out.print(current.data+" --> ");
            current = current.next;
        }
        System.out.println("null");
    }
    public void enqueue(int value){
        ListNode newNode = new ListNode(value);
        if(isEmpty()){
            front = newNode;
        }
        else{
            rear.next = newNode;
        }
        rear = newNode;
        length++;
    }
    public int dequeue(){
        if(isEmpty()){
            throw new RuntimeException("Empty Queue !!!");
        }
        int result = front.data;
        front = front.next;
        if(front==null){
            rear=null;
        }
        length--;
        return result;
    }
    public int length(){
        return length;
    }
    public int front(){
        if(isEmpty()){
            throw new RuntimeException("Empty Queue !!!");
        }
        return front.data;
    }
    public int last(){
        if(isEmpty()){
            throw new RuntimeException("Empty Queue !!!"); 
        }
        return rear.data;
    }
    public boolean isEmpty(){
        return length==0;
    }
    public static void main(String[] args){

        QueueLL queue = new QueueLL();
        queue.enqueue(10);
        queue.enqueue(15);
        queue.enqueue(5);
        queue.enqueue(20);
        queue.enqueue(30);

        queue.print();

        queue.dequeue();
        queue.print();
    }
}
