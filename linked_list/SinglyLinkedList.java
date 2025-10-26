public class SinglyLinkedList {

    private ListNode head;

    public static class ListNode {
        private int data;
        private ListNode next;

        public ListNode(int data){
            this.data = data;
            this.next = null;
        }
    }

    public void display(){
        ListNode current = head;
        while(current != null){
            System.out.print(current.data+" --> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public void insertAtBegin(int data){
        ListNode newNode = new ListNode(data);
        newNode.next = head;
        head = newNode;
    }

    public void insertAtEnd(int data){
        ListNode newNode = new ListNode(data);
        if(head == null){
            head = newNode;
            return;
        }
        ListNode current = head;
        while(current.next!=null){
            current=current.next;
        }
        current.next = newNode;
    }

    public void insertAtIndex(int data, int index){
        ListNode newNode = new ListNode(data);
        if(index==0){
            newNode.next = head;
            head = newNode;
        }
        ListNode current = head;
        for(int i=0; i<index-1; i++){
            current = current.next;
        }
        newNode.next = current.next;
        current.next = newNode;
    }

    public ListNode deleteAtBegin(){
        if(head==null){
            return null;
        }
        ListNode temp = head;
        temp.next = null;
        head = head.next;
        return temp;
    }

    public ListNode deleteAtEnd(){
        if(head==null || head.next==null){
            return head;
        }
        ListNode current = head; 
        while(current.next.next!=null){
            current=current.next;
        }
        ListNode temp = current.next;
        current.next = null;
        return temp;
    }

    public ListNode deleteAtIndex(int index){
        if(index==0){
            deleteAtBegin();
        }
        ListNode previous = head;
        ListNode current = previous.next;
        for(int i = 0; i< index-1; i++){
            previous = current;
            current = current.next;
        }
        previous.next = current.next;
        current.next = null;
        return current;
    }

    public boolean search(int data){
        ListNode current = head;
        while(current!=null){
            if(current.data == data){
                return true;
            }
            current=current.next;
        }
        return false;
    }
    public static void main(String[] args) {

        // SinglyLinkedList sll = new SinglyLinkedList();
        // sll.head = new ListNode(10);
        // ListNode secondNode = new ListNode(20);
        // ListNode thirdNode = new ListNode(30);
        // ListNode fourthNode = new ListNode(40);
        // ListNode fifthNode = new ListNode(50);
        // sll.head.next = secondNode;
        // secondNode.next = thirdNode;
        // thirdNode.next = fourthNode;
        // fourthNode.next = fifthNode;

        SinglyLinkedList sll2 = new SinglyLinkedList();

        sll2.insertAtEnd(10);
        sll2.insertAtEnd(20);
        sll2.insertAtEnd(30);
        sll2.insertAtEnd(40);

        sll2.insertAtIndex(69, 2);

        // sll2.deleteAtEnd();
        
        sll2.deleteAtIndex(2);

        sll2.display();

        System.out.println(sll2.search(40));

    }
    
}
