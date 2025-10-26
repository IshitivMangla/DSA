import java.util.ArrayList;

public class StrOperators {
    public static void main(String[] args) {
        System.out.println('a'+'b'); // 195
        System.out.println("a"+"b"); // ab
        System.out.println("ab");
        System.out.println((char)('a'+3));

        // changes 1 from int to Integer wrapper class and apply toString function on it to return a1
        System.out.println("a"+1);

        System.out.println("hello" + new ArrayList<>()); // also apply toString on ArrayList
        // for adding two or more complex data types atleast one of the value should be String
    
    }
}


