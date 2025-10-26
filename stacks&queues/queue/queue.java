import java.util.LinkedList;
import java.util.Queue;

public class queue {
    public static void main(String[] args) {
        

        Queue<String> myQueue = new LinkedList<String>(); // creats new queue

        // offer :- adds new element at the end of queue
        myQueue.offer("Rohit"); 
        myQueue.offer("Aditi");
        myQueue.offer("Sumit");
        myQueue.offer("Sohan");
        myQueue.offer("Shruti");

        // isEmpty() :- returns true if stack is empty
        System.out.println(myQueue.isEmpty());

        // size() :- returns size of the queue
        System.out.println(myQueue.size());

        // contains() :- returns true is element is inside of queue
        System.out.println(myQueue.contains("Aditi"));

        // peek() :- returns top element 
        System.out.println(myQueue.peek());

        // poll :- removes an element from the start of the queue
        myQueue.poll();
        myQueue.poll();
        String person = myQueue.poll();
        System.out.println(person);



    }
}
