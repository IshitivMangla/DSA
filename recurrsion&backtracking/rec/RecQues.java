public class RecQues {

    static int sum(int n){
        if (n==0) {
            return 0;
        }
        return sum(n-1)+n;
    }
    static int sumAlternative(int n){
        if (n==0) {
            return 0;
        }
        if (n%2==0) {
            return sumAlternative(n-1)-n;
        }
        else{
            return sumAlternative(n-1)+n; 
        } 
    }


    static int gcd(int x, int y){
        if (y%x==0) {
            return x;
        }
        return gcd(y%x, x);
    }

    static int gcd2(int x, int y){
        if (y==0) return x;
        return gcd(y, x%y);
    }

    static void multiples(int n, int i){
        if (i==1) {
            System.out.println(n*i);
            return;
        }
        multiples(n, i-1);
        System.out.println(n*i);
    }
    public static void main(String[] args) {
        // multiples(10, 5);
        // System.out.println(sum(10));
        // System.out.println(sumAlternative(10));
        System.out.println(gcd(24, 16));
    }
}
  