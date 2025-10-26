import java.util.LinkedList;
import java.util.Queue;

public class QueueQ {

    // static void displayRec(Queue<Integer> q){
    //     if(q.isEmpty()) return;
    //     int t = q.poll();
    //     System.out.print(t+" ");
    //     displayRec(q);
    //     q.add(t);
    // }
    static void displayItr(Queue<Integer> q){
        Queue<Integer> temp = new LinkedList<>();
        int item;
        while (q.size()>0) {
            item = q.remove();
            System.out.print(item+" ");
            temp.add(item);
        }
        while (temp.size()>0) {
            q.add(temp.poll());
        }
    }

    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);
        queue.add(50);

        // displayRec(queue);
        System.out.println();
        displayItr(queue);
    }
}