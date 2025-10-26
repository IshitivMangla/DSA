public class Sll {

    private ListNode head;

    private static class ListNode{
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
    public int len(){
        if(head == null){
            return 0;
        }
        int len = 0;
        ListNode current = head;
        while(current != null){
            len += 1;
            current = current.next;
        }
        return len;
    }

    public void insertAtBegin(int value){
        ListNode newNode = new ListNode(value);
        newNode.next = head;
        head = newNode;
    }

    public void insertAtEnd(int value){
        ListNode newNode = new ListNode(value);
        if(head ==  null){
            head = newNode;
            return;
        }
        ListNode current = head;
        while(current.next != null){
            current = current.next;
        }
        current.next = newNode;
    }

    public void insertAtIndex(int value, int index){
        ListNode newNode = new ListNode(value);
        if (index == 0) {
            newNode.next = head;
            head = newNode;
        }
        int pos = 0;
        ListNode current = head;
        while(pos < index-1){
            current = current.next;
            pos++;
        }
        newNode.next = current.next;
        current.next = newNode;
    }

    public ListNode deleteAtBegin(){
        if(head == null){
            return null;
        }
        ListNode temp = head;
        head = head.next;
        temp.next = null;
        return temp;
    }

    public ListNode deleteAtEnd(){
        if(head == null || head.next == null){
            return head;
        }
        ListNode prev = head;
        ListNode current = head.next;
        while (current.next != null) {
            prev = prev.next;
            current = current.next;
        }
        // ListNode temp = next;
        prev.next = null;
        return current;
    }

    public ListNode deleteAtIndex(int index){
        if(index == 0){
            ListNode temp = head;
            head = head.next;
            temp.next = null;
            return temp;
        }
        ListNode prev = head;
        int pos = 0;
        while(pos < index-1){
            prev = prev.next;
            pos++;
        }
        ListNode current = prev.next;
        prev.next = current.next;
        current.next = null;
        return current;

    }

    public int search(int value){
        int index = 0;
        ListNode current = head;
        while(current != null){
            if(current.data == value){
                return index;
            }
            current = current.next;
            index++;
        }
        return -1;
    }

    public ListNode reverse(ListNode head){
        if(head == null){
            return head;
        }
        ListNode previous = null;
        ListNode current = head;
        ListNode next = null;
        while(current!=null){
            next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        return previous;
    }
    public void removeDuplicates(){
        if(head==null){
            return;
        }
        ListNode current = head;
        while(current != null && current.next != null){
            if(current.data == current.next.data){
                current.next = current.next.next;
            }
            else{
                current = current.next;
            }
        }

    }

    public void deleteValue(int value){
        ListNode current = head;
        ListNode previous = current;
        while(current != null && current.data != value){
            previous = current;
            current = current.next;
        }
        if(current == null){
            return;
        }
        previous.next = current.next;
        current.next = null;
    }

    public ListNode insertInSortedList(int value){
        ListNode newNode = new ListNode(value);
        if(head==null){
            return newNode; 
        }
        ListNode current = head;
        ListNode previous = null;
        while(current!=null && current.data < value){
            previous = current;
            current = current.next;   
        }
        previous.next = newNode;
        newNode.next = current;
        return head;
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

    public static void main(String[] args) {
        // Sll ssl = new Sll();
        // ssl.head = new ListNode(10);
        // ListNode second = new ListNode(5);
        // ListNode third = new ListNode(19);
        // ListNode fourth = new ListNode(24);
        // ssl.head.next = second;
        // second.next = third;
        // third.next = fourth;
        // // printSll(head1);

        // ssl.display();
        // System.out.println(ssl.len());

        // ssl.insertAtBegin(101);
        // ssl.insertAtEnd(69);
        // ssl.insertAtIndex(200, 3);

        // System.out.println(ssl.search(200));
        // System.out.println(ssl.search(20));

        // ssl.display();

        // // ListNode reverse = ssl.reverse(ssl.head);
        // // ssl.display(reverse);

        // ssl.display();

        // ssl.deleteAtBegin();
        // ssl.deleteAtEnd();
        // ssl.deleteAtIndex(2);

        // ssl.display();


        // Sll sll = new Sll();
        // sll.head = new ListNode(10);
        // ListNode secondnode = new ListNode(10);
        // ListNode thirdnode = new ListNode(19);
        // ListNode fourthnode = new ListNode(24);
        // ListNode fifthnode = new ListNode(24);
        // sll.head.next = secondnode;
        // secondnode.next = thirdnode;
        // thirdnode.next = fourthnode;
        // fourthnode.next = fifthnode;
        // sll.removeDuplicates();

        // sll.insertInSortedList(15);
        // sll.insertInSortedList(35);
        // sll.deleteValue(19);

        // sll.display();
        // System.out.println("Hello");

        Sll sll1 = new Sll();
        sll1.head = new ListNode(10);
        ListNode s1n1 = new ListNode(20);
        ListNode s1n2 = new ListNode(30);
        ListNode s1n3 = new ListNode(40);
        ListNode s1n4 = new ListNode(50);
        sll1.head.next = s1n1;
        s1n1.next = s1n2;
        s1n2.next = s1n3;
        s1n3.next = s1n4;

        sll1.display();

        Sll sll2 = new Sll();
        sll2.head = new ListNode(5);
        ListNode s2n1 = new ListNode(15);
        ListNode s2n2 = new ListNode(25);
        ListNode s2n3 = new ListNode(30);
        ListNode s2n4 = new ListNode(55);
        sll2.head.next = s2n1;
        s2n1.next = s2n2;
        s2n2.next = s2n3;
        s2n3.next = s2n4;

        sll2.display();

        Sll mergedSll = new Sll();
        mergedSll.head = mergeSortedList(sll1.head, sll2.head);
        mergedSll.display();
    }
}

