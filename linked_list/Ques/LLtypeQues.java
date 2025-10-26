public class LLtypeQues {

    static boolean isHappy(int n) {
        int fast = n;
        int slow = n;

        do{
            fast = findDigitSquare(findDigitSquare(n));
            slow = findDigitSquare(n);
        }while(fast!=slow);

        if (slow == 1) {
            return true;
        }
        return false;
    }

    static int findDigitSquare(int n){
        int ans = 0;
        while (n>0) {
            int rem = n%10;
            ans = rem*rem;
            n = n/10;
        }
        return ans;
    }
    public static void main(String[] args) {
        int n1 = 19;
        int n2 = 20;
        boolean x1 = isHappy(n1);
        boolean x2 = isHappy(n2);
        System.out.println(x1);
        System.out.println(x2);
    }
}
