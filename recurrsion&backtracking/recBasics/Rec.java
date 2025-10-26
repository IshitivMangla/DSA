public class Rec {

    public static void printn(int n){
        if (n<=0) {
            return;
        }
        System.out.print(n+" ");
        printn(n-1);
    }
    public static void printn2(int n){
        if (n<=0) {
            return;
        }
        printn2(n-1);
        System.out.print(n+" ");
    }
    public static int fact(int n){
        if (n<2) {
            return 1;
        }
        return n*fact(n-1);
    }
    static int fib(int n){
        if (n <= 1)
            return n;

        return fib(n - 1) + fib(n - 2);
    }
    public static int sumOfDigits(int n){
        if (n<=0) {
            return 0;
        }
        return (n%10) + sumOfDigits(n/10);
    }
    public static int productOfDigits(int n){
        if (n<=0) {
            return 1;
        }
        return (n%10) * productOfDigits(n/10);
    }
    public static void reverse(int n){
        reverse(n, 0);
    }

    private static void reverse(int n, int revNum){
        if (n<=0) {
            return;
        }
        reverse((n/10) , (revNum*10)+(n%10));
    }
    public static int countZeros(int n){
        return countZeros(n, 0);
    }
    private static int countZeros(int n, int c){
        if (n==0) {
            return c;
        }
        else if(n%10==0){
            return countZeros(n/10, c+1);
        }
        return countZeros(n, c);
    }

    public static int toZero(int n){
        return toZero(n, 0);
    }
    private static int toZero(int n, int c){
        if (n==0) {
            return c;
        }
        else if(n%2==0){
            return toZero(n/2, c+1);
        }
        return toZero(n-1, c+1);
    }

    public static void main(String[] args) {
        printn(10);
        System.out.println();
        printn2(10);
        System.out.println();
        System.out.println(fact(10));
        System.out.println(fib(10));
        System.out.println(sumOfDigits(1342));
        System.out.println(productOfDigits(1342));
        // System.out.println(reverse(1342));
        System.out.println(toZero(83));
    }
}