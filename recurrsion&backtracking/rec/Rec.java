public class Rec {

    static boolean isSorted(int[] arr, int n){
        if (n==0 || n== 1) {
            return true;
        }
        return arr[n-1]>arr[n-2] && isSorted(arr, n-1);
    }

    static int binarySearch(int[] arr, int target){
        return binarySearch(arr, target, 0, arr.length-1);
    }

    private static int binarySearch(int[] arr, int target, int s, int e){
        int mid = s + (e-s)/2;
        if (s>e) {
            return -1;
        }
        else if (arr[mid]>target) {
            return binarySearch(arr, target, s, mid-1);
        }
        else if (arr[mid]<target) {
            return binarySearch(arr, target, mid+1, e);
        }
        return mid;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9};
        // System.out.println(isSorted(arr, arr.length));
        System.out.println(binarySearch(arr, 6));
    }
}