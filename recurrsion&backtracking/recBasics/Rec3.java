import java.util.Arrays;

public class Rec3 {

    public static void triangle1(int r){
        triangle1(r, 0);
    }

    private static void triangle1(int r, int i){
        if (r==0) {
            return;
        }
        if(i<r){
            System.out.print("*");
            triangle1(r, i+1);
        }
        else{
            System.out.println();
            triangle1(r-1, 0);
        }
    }

    public static void triangle2(int r){
        triangle2(r, 0);
    }

    private static void triangle2(int r, int i){
        if (r==0) {
            return;
        }
        if(i<r){
            triangle2(r, i+1);
            System.out.print("*");
        }
        else{
            triangle2(r-1, 0);
            System.out.println();
        }
    }

    public static void bubbleSort(int[] arr){
        bubbleSort(arr, arr.length, 0);
    }
    public static void bubbleSort(int[] arr, int n, int i){
        if (n==0) {
            return;
        }
        if (i<n-1) {
            if (arr[i]>arr[i+1]) {
                int temp = arr[i];
                arr[i] = arr[i+1];
                arr[i+1] = temp;
            }
            bubbleSort(arr, n, i+1);
        }
        else {
            bubbleSort(arr, n-1, 0);
        }
    }
    
    public static void selectionSort(int[] arr){
        selectionSort(arr, arr.length, 0, 0);
    }
    public static void selectionSort(int[] arr, int n, int i, int max){
        if (n==0) {
            return;
        }
        if (i<n) {
            if (arr[i]>arr[max]) {
                selectionSort(arr, n, i+1, i);
            }
            else{
                selectionSort(arr, n, i+1, max);
            }
            
        }
        else {
            int temp = arr[max];
            arr[max] = arr[n-1];
            arr[n-1] = temp;
            selectionSort(arr, n-1, 0,0);
        }
    }

    public static void main(String[] args) {
        triangle1(10);
        triangle2(10);
        System.out.println();
        int[] arr = {2,8,6,4,3};
        bubbleSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
