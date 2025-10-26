import java.util.Arrays;

public class ArrQues {

    static int min(int[] arr){
        int min = arr[0];
        for(int i : arr){
            if(i<min){
                min = i;
            }
        }
        return min;
    }
    static int max(int[] arr){
        int max = arr[0];
        for(int i : arr){
            if(i>max){
                max = i;
            }
        }
        return max;
    }

    static int[] reverse(int[] arr){
        int n = arr.length;
        int[] reverseArr = new int[n];
        for(int i = n-1; i>=0; i--){
            reverseArr[n-1-i] = arr[i];
        }
        return reverseArr;
    }
    static int[] reverse2(int[] arr){
        int s = 0;
        int e = arr.length-1;
        while(s<e){
            int temp = arr[s];
            arr[s] = arr[e];
            arr[e] = temp;
            s++;
            e--;
        }
        return arr;
    }
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50,60,70,80,90};
        int[] reverseArr = reverse2(arr);
        System.out.println(Arrays.toString(reverseArr));
    }
}
