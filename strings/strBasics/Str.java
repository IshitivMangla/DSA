import java.util.Arrays;

public class Str {

    static boolean isPalindrome(String str){
        str = str.toLowerCase();
        int n = str.length();
        for(int i = 0; i<n/2; i++){
            if (str.charAt(i) != str.charAt(n-1-i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        
        String a = "hello";

        // creating new objects in heaps as strings are immutable
        a = "hellaluiyah";

        char[] arr = a.toCharArray();
        System.out.println(Arrays.toString(arr));

        System.out.println(a);

        String n1 = "hello";
        String n2 = "hello";
        System.out.println(n1==n2); // returns true as n1 and n2 are same objects

        String s1 = new String("hello");
        String s2 = new String("hello");
        System.out.println(s1==s2); // returns false as s1 and s2 are different objects
        System.out.println(s1.equals(s2)); // returns true as their value is same

        System.out.println(a.charAt(0)); // returns char at index 0

        String line = "hello! there how are you";
        String[] wordArr = line.split(" ");
        System.out.println(Arrays.toString(wordArr));

        String p = "Accba";
        System.out.println(isPalindrome(p));
        
    }
}