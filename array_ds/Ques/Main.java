import java.util.Arrays;

public class Main {

    static int[] oddArr(int[] arr){
        int count = 0;
        for(int n:arr){
            if(n%2!=0){
                count++;
            }
        }
        int[] odd = new int[count];
        int i = 0;
        for(int n:arr){
            if(n%2!=0){
                odd[i] = n;
                i++;
            }
        }
        return odd;
    }

    static void reverse(int[] arr){
        int s = 0;
        int e = arr.length-1;
        while (s<e) {
            int temp = arr[s];
            arr[s] = arr[e];
            arr[e] = temp;
            s++;
            e--;
        }
    }

    static int min(int[] arr) {
        int min = arr[0];
        for(int i: arr){
            if(i<min){
                min=i;
            }
        }
        return min;
    }

    static int secondMax(int[] arr) {
        int max = Integer.MIN_VALUE;
        int secMax = Integer.MAX_VALUE;
        for(int i: arr){
            if(i>max){
                secMax = max;
                max = i;
            }
            else if(i>secMax && i!=max){
                secMax = i;
            }
        }
        return secMax;
    }

    static void zeroAtLast(int[] arr){
        int i = arr.length-2;
        int j = arr.length-1;
        
        while (i>=0) {
            if (arr[i]==0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i--;
                j--;
            }
            if (arr[j]==0) {
                j--;
            }
            if (i>=0) {
                if (arr[i]!=0) {
                    i--;
                }
            }      
            
        }
    }
    

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9};
        System.out.println(Arrays.toString(arr));
        
        int[] oddArray = oddArr(arr);
        System.out.println(Arrays.toString(oddArray));

        reverse(oddArray);
        System.out.println(Arrays.toString(oddArray));

        int min = min(oddArray);
        System.out.println(min);

        int secondMax = secondMax(oddArray);
        System.out.println(secondMax);

        int[] zarr = {0,2,0,3,0,4,0,6,0,0,7,9,0,0};
        zeroAtLast(zarr);
        System.out.println(Arrays.toString(zarr));   

    }
}