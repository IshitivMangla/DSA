import java.util.Arrays;

public class BSQ {

    static int binarySearchCiel(int[] arr, int target){
        if(target > arr[arr.length-1]){
            return -1;
        }
        int start = 0;
        int end = arr.length-1;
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
        return start;
    }

    public static int[] searchRange(int[] nums, int target) {
        int[] ans = {-1, -1};
        int start = 0;
        int end = nums.length-1;
        while (start <= end) {
            int mid = start + (end-start)/2;

            if (target==nums[mid]) {
                ans[0] = start;
                ans[1] = mid;
                return ans;
            }
            if (target < nums[mid]) {
                end = mid - 1;
            }
            else{
                start = mid + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {5,7,7,8,8,10};
        int[] ans = searchRange(nums, 8);
        System.out.println(Arrays.toString(ans));
    }
}