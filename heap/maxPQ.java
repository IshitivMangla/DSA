// in max heap priority queue all elements of a queue should be less than its parent
// is its a complete binary tree
public class maxPQ {

    int[] heap;
    int n;

    public maxPQ(int capacity){
        this.heap = new int[capacity+1];
        this.n=0;
    }

    public boolean isEmpty(){
        return n==0;
    }

    public int size(){
        return n;
    }

    public void printMaxpq(){
        for(int i=0; i<=n; i++){
            System.out.print(heap[i]+" ");
        }
    }

    // resizes heap when it is full
    public void resize(int capacity){
        int[] temp = new int[capacity];
        for(int i=0; i<n; i++){
            temp[i] = heap[i];
        }
        heap = temp;
    }

    public void insert(int x){
        if(n==heap.length-1){
            resize(heap.length*2);
        }
        n++;
        heap[n]=x;
        swim(n);
    }

    public void swim(int k){
        // here k/2 postion contains the parent element of k
        while(k>1 && heap[k/2]<heap[k]){
            int temp = heap[k/2];
            heap[k/2] = heap[k];
            heap[k] = temp;
            k=k/2;
        }
    }

    public static void main(String[] args){
        maxPQ pq = new maxPQ(5);
        pq.insert(10);
        pq.insert(40);
        pq.insert(60);
        pq.insert(80);
        pq.insert(20);
        pq.insert(50);
        pq.insert(100);
        pq.printMaxpq();
        System.out.println();
        System.out.println(pq.isEmpty());
        System.out.println(pq.size());
    }
}