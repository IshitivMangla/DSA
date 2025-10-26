public class StacksArr {

    public static class Stack {
        // private int n;
        private int[] stack = new int[100];
        private int index = 0;

        // Stack(int n){
        //     this.n = n;
        // }

        void push(int data) {
            if(isFull()){
                System.out.println("Stack is full");
                return;
            }
            stack[index] = data;
            index++;
        }

        int peek(){
            if (index==0) {
                System.out.println("Stack is empty");
                return -1;
            }
            return stack[index-1];
        }

        int pop(){
            if (index==0) {
                System.out.println("Stack is empty");
                return -1;
            }
            int top = stack[index-1];
            stack[index-1] = 0;
            index--;
            return top;
        }

        void display(){
            for(int i = 0; i<index; i++){
                System.out.print(stack[i]+" ");
            }
            System.out.println();
        }

        int size(){
            return index;
        }

        boolean isEmpty() {
            if(index==0) return true;
            else return false;
        }

        boolean isFull() {
            if(index==stack.length) return true;
            else return false;
        }

    }

    public static void main(String[] args) {
        Stack st = new Stack();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        st.push(50);

        st.display();
        System.out.println(st.size());
        System.out.println(st.peek());
        System.out.println(st.pop());

    }
}
