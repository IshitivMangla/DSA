// package array_ds;

public class Array {
    public static void printArray(int[] arr){
        for(int i : arr){
            System.out.println(i);
        }
    }
    public static int[] removeEven(int[] arr){
        int oddnums = 0;
        int n = arr.length;
        for(int i : arr){
            if(i%2!=0){
               oddnums++; 
            }
        }
        int[] array = new int[oddnums];
        int oddIdx = 0;
        for(int i=0; i<n; i++){
            if(arr[i]%2!=0){
                array[oddIdx] = arr[i];
                oddIdx++; 
            }
        }
        return array;
    }
    public static int[] reverseArray(int[] arr){
        int idx = 0;
        int n = arr.length;
        int[] reverse = new int[n];
        for(int i=n-1; i>=0; i--){
            reverse[idx] = arr[i];
            idx++;
        }
        return reverse;
    }
    public static int[] reverseArray2(int[] arr){
        int start = 0;
        int end = arr.length-1;
        while (start<end) {
           int temp = arr[start];
           arr[start] = arr[end];
           arr[end] = temp;
           start++;
           end--;
        }
        return arr;
    }
    public static int min(int[] arr){
        int min = arr[0];
        for(int i : arr){
            if(i<min){
                min = i;
            }
        }
        return min;
    }
    public static int max(int[] arr){
        int max = arr[0];
        for(int i : arr){
            if(i>max){
                max = i;
            }
        }
        return max;
    }
    public static int secondmax(int[] arr){
        int max = Integer.MIN_VALUE;
        int secondmax = Integer.MAX_VALUE;
        for(int i : arr){
            if(i>max){
                secondmax = max;
                max = i;
            }
            else if(i>secondmax && i!=max){
                secondmax = i;
            }
        }
        return secondmax;
    }
    public static int[] resize(int[] arr, int capacity){
        int[] temp = new int[capacity];
        int n = arr.length;
        for(int i = 0; i < n; i++){
            temp[i] = arr[i];
        }
        return temp;
    }
    // public static int missingNum(int[] arr, int start, int end){
    //     boolean match = false;
    //     int misNum = arr[0];
    //     for(int i=start; i<end+1; i++){
    //         for(int j : arr){
    //             if(i==j){
    //                 match = true;
    //             }
    //         }
    //         if(match==false) {
    //             misNum=i;
    //         }
    //     }
    //     return misNum;
    // }
    // public void createArray(){
    //     int[] array = {11,34,16,7,53};
    //     array[4]=60;
    //     printArray(array);
    //     System.out.println();
    //     printOddnum(array);
    // }

    public static void main(String[] args) {
        int[] arr = {11,34,16,7,53};

        printArray(arr);
        System.out.println();

        int[] oddArray = removeEven(arr);
        printArray(oddArray);
        System.out.println();

        int[] reverseArray = reverseArray(arr);
        printArray(reverseArray);
        System.out.println();

        int[] reverseArray2 = reverseArray2(arr);
        printArray(reverseArray2);
        System.out.println();

        System.out.println(min(arr));
        System.out.println(max(arr));
        System.out.println();

        System.out.println(arr.length);
        arr = resize(reverseArray2, 10);
        System.out.println(arr.length);
        System.out.println();

        // int[] arr2 = {10,11,12,13,17,18,15,14};
        // int mis_num = missingNum(arr2, 10, 18);
        // System.out.println(mis_num);
    }
}
