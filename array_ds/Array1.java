import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Array1 {
    public static void main(String[] args) {
        int[] arr = new int[5];

        ArrayList<Integer> list  = new ArrayList<>(5);
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        list.add(60);

        list.get(2);
        list.contains(10);
        list.remove(2);
        list.set(2, 35);

        list.indexOf(50);
        list.isEmpty();

        Scanner scanner = new Scanner(System.in);
        for(int i=0; i<arr.length; i++){         
            arr[i] = scanner.nextInt();
            // System.out.print(" ");
        }
        for(int i : arr){
            System.out.print(i+" ");
        }
        System.out.println(Arrays.toString(arr));
        scanner.close();
    }

    
}
