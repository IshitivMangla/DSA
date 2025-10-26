import java.util.Arrays;

public class RecSort {

    public static int[] mergeSort(int[] arr) {
        if (arr.length == 1) {
            return arr;
        }
        int mid = arr.length / 2;
        int[] left = mergeSort(Arrays.copyOfRange(arr, 0, mid));
        int[] right = mergeSort(Arrays.copyOfRange(arr, mid, arr.length));
        return sortedMerge(left, right);
    }

    // we can also take arr[i+j] index istead of using variable k
    public static int[] sortedMerge(int[] arr1, int[] arr2) {
        int[] mix = new int[arr1.length + arr2.length];
        int i = 0;
        int j = 0;
        int k = 0;
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] < arr2[j]) {
                mix[k] = arr1[i];
                i++;
            } else {
                mix[k] = arr2[j];
                j++;
            }
            k++;
        }

        while (j < arr2.length) {
            mix[k] = arr2[j];
            j++;
            k++;
        }

        while (i < arr1.length) {
            mix[k] = arr1[i];
            i++;
            k++;
        }

        return mix;
    }

    public static void quickSort(int[] arr){
        quickSort(arr, 0, arr.length-1);
    }

    private static void quickSort(int[] arr, int low, int high){
        if (low>=high) {
            return;
        }
        int s = low;
        int e = high;
        int m = s + (e-s)/2;
        int pivot = arr[m];

        while (s <= e) {
            while (arr[s] < pivot) {
                s++;
            }
            while (arr[e] > pivot) {
                e--;
            }

            // it might be possible that this condition can voilate because of above loops
            if (s <= e) {
                int temp = arr[s];
                arr[s] = arr[e];
                arr[e] = temp;
                s++;
                e--;   
            }
        }

        // pivot is at the correct position now
        quickSort(arr, low, e);
        quickSort(arr, s, high);
    }

    public static void main(String[] args) {
        int[] arr = {2,8,6,4,3};
        // int[] sorted = mergeSort(arr);
        // System.out.println(Arrays.toString(sorted));
        quickSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
