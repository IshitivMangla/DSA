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
    public void display(ListNode head){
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

    public void insertAtIndexRecusrive(int data, int index){
        ListNode newNode = new ListNode(data);
        insertAtIndexRecusrive(newNode, head, index, 0);
    }

    private void insertAtIndexRecusrive(ListNode newNode, ListNode current, int index, int currentIndex){
        if(head == null){
            head = newNode;
            return;
        }
        if (currentIndex==index-1) {
            newNode.next = current.next;
            current.next = newNode;
            return;
        }
        insertAtIndexRecusrive(newNode, current.next,index,currentIndex+1);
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

    public void removeDuplicates(){
        ListNode current = head;
        while (current.next!=null) {
            if (current.data == current.next.data) {
                ListNode temp = current.next;
                current.next = temp.next;
                temp.next = null;
            }
            else{
                current=current.next;
            }
        }
    }

    public static ListNode mergeSortedList2(ListNode c1, ListNode c2){
        SinglyLinkedList ml = new SinglyLinkedList();
        while (c1!=null && c2!=null) {
            if (c1.data>=c2.data) {
                ml.insertAtEnd(c1.data);
                c1 = c1.next;
            }
            else{
                ml.insertAtEnd(c2.data);
                c2 = c2.next;
            }
        }
        
        while (c2!=null) {
            ml.insertAtEnd(c2.data);
            c2 = c2.next;
        }
        
        while (c1!=null) {
            ml.insertAtEnd(c1.data);
            c1 = c1.next;
        }
        
        return ml.head;
    }
    public static ListNode mergeSortedList(ListNode a, ListNode b){
        ListNode sorted = new ListNode(0);
        ListNode tail = sorted;
        while(a != null && b != null){
            if(a.data <= b.data){
                tail.next = a;
                a = a.next;
            }
            else{
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
        }
        if(a==null){
            tail.next=b;
        }
        else{
            tail.next=a;
        }
        return sorted.next;
    }

    public boolean detectCycle(){
        ListNode sp = head;
        ListNode fp = head;
        while (fp != null && fp.next != null) {
            sp = sp.next;
            fp = fp.next.next;
            if (sp == fp) {
                return true;
            }
        }
        return false;
    }
    public ListNode detectCycleStart(){
        ListNode sp = head;
        ListNode fp = head;
        while (fp != null && fp.next != null) {
            sp = sp.next;
            fp = fp.next.next;
            if (sp == fp) {
                ListNode c = head;
                while (c!=sp) {
                    c=c.next;
                    sp=sp.next;
                }
                return sp;
            }
        }
        return null;
    }
    public ListNode mid(){
        ListNode sp = head;
        ListNode fp = head;
        while (fp!=null && fp.next !=null) {
            sp = sp.next;
            fp = fp.next.next;
        }
        return sp;
    }

    public int detectCyclelength(){
        ListNode sp = head;
        ListNode fp = head;
        while (fp != null && fp.next != null) {
            sp = sp.next;
            fp = fp.next.next;
            if (sp == fp) {
                int length = 0;
                do {
                    sp=sp.next;
                    length++;
                } while (sp!=fp);
                return length;
            }
        }
        return 0;
    }
    public void reverse(){
        if (head==null || head.next!=null) {
            return;
        }
        ListNode p = null;
        ListNode c = head;
        ListNode n = head.next;
        while (c!=null) {
            c.next=p;
            p=c;
            c=n;
            if (n!=null) {  
                n=n.next;
            }
        }
        head = p;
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
        sll2.insertAtEnd(10);
        sll2.insertAtEnd(10);
        sll2.insertAtEnd(10);
        sll2.insertAtEnd(20);
        sll2.insertAtEnd(20);
        sll2.insertAtEnd(30);
        sll2.insertAtEnd(40);
        sll2.insertAtEnd(40);
        sll2.insertAtEnd(40);

        sll2.insertAtIndex(69, 2);

        // sll2.deleteAtEnd();
        
        sll2.deleteAtIndex(2);

        sll2.display();

        // sll2.insertAtIndexRecusrive(6969, 2);

        sll2.display();

        sll2.removeDuplicates();

        sll2.display();

        System.out.println(sll2.search(40));

        System.out.println(sll2.mid().data);

        SinglyLinkedList s1 = new SinglyLinkedList();
        s1.insertAtEnd(10);
        s1.insertAtEnd(20);
        s1.insertAtEnd(30);
        s1.insertAtEnd(40);
        s1.insertAtEnd(50);
        SinglyLinkedList s2 = new SinglyLinkedList();
        s2.insertAtEnd(15);
        s2.insertAtEnd(20);
        s2.insertAtEnd(25);
        s2.insertAtEnd(35);
        s2.insertAtEnd(40);
        s2.insertAtEnd(45);
        s2.insertAtEnd(55);
        s2.insertAtEnd(65);
        s2.insertAtEnd(75);


        SinglyLinkedList mergedSll = new SinglyLinkedList();
        mergedSll.head = mergeSortedList(s1.head, s2.head);
        mergedSll.display();


    }
    
}
