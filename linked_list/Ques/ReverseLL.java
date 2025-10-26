public class ReverseLL {

    private ListNode head;

    public static class ListNode {
        private int data;
        private ListNode next;

        public ListNode(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public void display() {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.data + " --> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public void insertAtEnd(int data) {
        ListNode newNode = new ListNode(data);
        if (head == null) {
            head = newNode;
            return;
        }
        ListNode current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public static ListNode mergeSortedList(ListNode a, ListNode b) {
        ListNode sorted = new ListNode(0);
        ListNode tail = sorted;
        while (a != null && b != null) {
            if (a.data <= b.data) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
        }
        if (a == null) {
            tail.next = b;
        } else {
            tail.next = a;
        }
        return sorted.next;
    }

    public ListNode mid(ListNode head) {
        ListNode sp = head;
        ListNode fp = head;
        while (fp != null && fp.next != null) {
            sp = sp.next;
            fp = fp.next.next;
        }
        return sp;
    }

    public ListNode mergeSort(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode mid = mid(head);
        ListNode left = mergeSort(head);
        ListNode right = mergeSort(mid);
        return mergeSortedList(left, right);
    }

    public ListNode reverse(ListNode head){
        if (head==null || head.next!=null) {
            return head;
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
        return p;
    }

    public ListNode reverseBetween(ListNode head, int left, int right){
        if (left==right) {
            return head;
        }
        ListNode current = head;
        ListNode prev = null;
        for(int i = 0; current!=null && i<left-1; i++){
            prev = current;
            current = current.next;
        }
        ListNode last = prev;
        ListNode newEnd = current;
        ListNode next = current.next;
        for(int i = 0; i<right-left+1;i++){
            while (current!=null) {
                current.next=prev;
                prev=current;
                current=next;
                if (next!=null) {  
                    next=next.next;
                }
            }
        }
        if (last!=null) {
            last.next = prev;
        }
        else{
            head = prev;
        }
        newEnd.next = current;
        return head;
    }

    public boolean isPalindrome(ListNode head) {
        ListNode mid = mid(head);
        ListNode secondHead = reverse(mid);
        ListNode revHead = secondHead;
        ListNode current = head;
        while (current!=null && secondHead!=null) {
            if (current.data!=secondHead.data) {
                break;
            }
            current=current.next;
            secondHead=secondHead.next;
        }
        reverse(revHead); 
        return head==null || secondHead==null;
    }

    public void reOrder(ListNode head){
        if (head==null||head.next==null) {
            return;
        }
        ListNode mid = mid(head);
        ListNode secondHead = reverse(mid);
        ListNode firstHead = head;
        while (firstHead!=null && secondHead!=null){
            ListNode temp = firstHead.next;
            firstHead.next = secondHead;
            firstHead = temp;

            temp=secondHead.next;
            secondHead.next=firstHead;
            secondHead=temp;
        }
        if (firstHead!=null) {
            firstHead.next = null;
        }
    }

    public static void main(String[] args) {
        ReverseLL sll = new ReverseLL();
        sll.insertAtEnd(10);
        sll.insertAtEnd(20);
        sll.insertAtEnd(30);
        sll.insertAtEnd(40);
        sll.insertAtEnd(50);
        sll.reOrder(sll.head);
        sll.display();
        // sll.insertAtEnd(60);
        // boolean pal = sll.isPalindrome(sll.head);
        // System.out.println(pal);
    }

}
