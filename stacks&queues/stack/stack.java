import java.util.Stack;

public class stack {
    public static void main(String[] args) {
        
        Stack<String> myStack = new Stack<String>();

        // empty() :- returns true if stack is empyt
        System.out.println(myStack.empty());

        myStack.push("COD"); // adds new element at the top of a stack
        myStack.push("BGMI");
        myStack.push("ALU");
        myStack.push("Cyberpunk");
        myStack.push("RDR2");


        System.out.println(myStack.empty());


        System.out.println(myStack); // prints all elemmts of a stack


        // peek() :- returns ther top element of stack but does not removes it from the stack
        System.out.println(myStack.peek());


        // search() :- returns the postion of element from top
        System.out.println(myStack.search("BGMI"));

        myStack.pop(); // removes top elemts of a stack
        // myStack.pop();
        // myStack.pop();
        // myStack.pop();
        String favGame = myStack.pop(); // pops the elememt and stores it into a variable
        System.out.println(favGame);




    }
}


