import java.util.NoSuchElementException;

public class Dll {

    private ListNode head;
    private ListNode tail;
    
    public static class ListNode{
        int data;
        ListNode next;
        ListNode prev;

        public ListNode(int data){
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }
    public void insertAtEnd(int value){
        ListNode newNode = new ListNode(value);
        if(head==null){
            head = newNode;
        }else{
            tail.next = newNode;
        }
        newNode.prev = tail;
        tail = newNode;
    }
    public void insertAtBegin(int value){
        ListNode newNode = new ListNode(value);
        if(tail==null){
            tail=newNode;
        }else{
            head.prev=newNode;
        }
        newNode.next = head;
        head = newNode;
    }
    public void display(){
        ListNode current = head;
        while(current!=null){
            System.out.print(current.data+" --> ");
            current = current.next;
        }
        System.out.println("null");
    }
    public void displayReverse(){
        ListNode current = tail;
        while(current!=null){
            System.out.print(current.data+" --> ");
            current = current.prev;
        }
        System.out.println("null");
    }

    public ListNode deleteAtBegin(){
        if(head==null){
            throw new NoSuchElementException();
        }
        ListNode temp = head;
        if(head==tail){
            tail=null;
        }else{
            head.next.prev = null;
        }
        head = head.next;
        temp.next = null;
        return temp;
    }
    public ListNode deleteAtEnd(){
        if(head==null){
            throw new NoSuchElementException();
        }
        ListNode temp = tail;
        if(head==tail){  
            head=null;
        }else{
            tail.prev.next = null;
        }
        tail = tail.prev;
        temp.prev = null;
        return temp;
    }
    public static void main(String[] args) {
        Dll dll = new Dll();
        dll.insertAtEnd(10);
        dll.insertAtEnd(20);
        dll.insertAtEnd(30);
        dll.insertAtEnd(40);
        dll.insertAtEnd(50);
        dll.insertAtBegin(100);
        dll.insertAtBegin(200);

        dll.deleteAtBegin();
        dll.deleteAtEnd();

        dll.display();
        dll.displayReverse();
    }

}
