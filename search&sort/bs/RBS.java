public class RBS {

    static int search(int[] arr, int target){
        int pivot = findpivot(arr);
        int n = arr.length-1;
        if (pivot == -1) {
            return binarySearch(arr, target, 0, n);
        }

        if (arr[pivot] == target) {
            return pivot;
        }
        if (arr[0] <= target) {
            return binarySearch(arr, target, 0, pivot-1);
        }
        else {
            return binarySearch(arr, target, pivot+1, n);
        }
    }

    static int findpivot(int[] arr){
        int s = 0;
        int e = arr.length-1;
        int mid = s + (e-s)/2;

        while (s < e) {
            if (mid < e && arr[mid] > arr[mid+1]) {
                return mid;
            }
            else if (mid > s && arr[mid] < arr[mid-1]) {
                return mid-1;
            }
            else if(arr[s] >= arr[mid]){
                e = mid-1;
            }
            else if(arr[e] < arr[mid]){
                s = mid;
            }
        }
        return -1;
    }

    static int binarySearch(int[] arr, int target, int start, int end){
    
        while (start <= end) {
            int mid = start + (end-start)/2;

            if (target==arr[mid]) {
                return mid;
            }
            if (target < arr[mid]) {
                end = mid - 1;
            }
            else{
                start = mid + 1;
            }
        }
        return -1;
    }

    
    public static void main(String[] args) {
        
    }
}