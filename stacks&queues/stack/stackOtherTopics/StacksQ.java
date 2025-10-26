import java.util.Stack;


public class StacksQ {

    static void displayRec(Stack<Integer> st) {
        if(st.size()==0) return;
        int top  = st.pop();
        displayRec(st);
        System.out.print(top+" ");
        st.push(top);
    }

    static void insertAtIndex(Stack<Integer> st, int data, int index) {
        Stack<Integer> temp = new Stack<>();
        while(st.size()>index){
            temp.push(st.pop());
        }
        st.push(data);
        while (temp.size()>0) {
            st.push(temp.pop());
        }
    }

    static void deleteAtIndex(Stack<Integer> st, int index) {
        Stack<Integer> temp = new Stack<>();
        while(st.size()>index){
            temp.push(st.pop());
        }
        st.pop();
        while (temp.size()>0) {
            st.push(temp.pop());
        }
    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);

        System.out.println(st);


        // reversing a stack
        Stack<Integer> rt = new Stack<>();
        while(st.size()>0){
            rt.push(st.pop());
        }

        System.out.println(rt);

        insertAtIndex(rt, 100, 3);
        System.out.println(rt);
        deleteAtIndex(rt, 3);

        displayRec(rt);
    }
}