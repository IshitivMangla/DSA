public class MergeSortLL {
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
    public ListNode mid(ListNode head){
        ListNode sp = head;
        ListNode fp = head;
        while (fp!=null && fp.next !=null) {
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
        return mergeSortedList(left,right);
    }
    public static void main(String[] args) {


        MergeSortLL s1 = new MergeSortLL();
        s1.insertAtEnd(10);
        s1.insertAtEnd(20);
        s1.insertAtEnd(30);
        s1.insertAtEnd(40);
        s1.insertAtEnd(50);
        MergeSortLL s2 = new MergeSortLL();
        s2.insertAtEnd(15);
        s2.insertAtEnd(20);
        s2.insertAtEnd(25);
        s2.insertAtEnd(35);
        s2.insertAtEnd(40);
        s2.insertAtEnd(45);
        s2.insertAtEnd(55);
        s2.insertAtEnd(65);
        s2.insertAtEnd(75);


        MergeSortLL mergedSll = new MergeSortLL();
        mergedSll.head = mergeSortedList(s1.head, s2.head);
        mergedSll.display();


    }
    
}

