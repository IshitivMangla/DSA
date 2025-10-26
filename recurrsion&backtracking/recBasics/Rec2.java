import java.util.ArrayList;

public class Rec2 {

    public static boolean isSorted(int[] arr){
        return isSorted(arr, 0);
    }

    private static boolean isSorted(int[] arr, int i){
        if (i == arr.length-1) {
            return true;
        }
        return arr[i]<=arr[i+1] && isSorted(arr, i+1);
    }

    public static int findIndex(int[] arr, int key){
        return findIndex(arr, key, 0);
    }
    private static int findIndex(int[] arr, int key, int i){
        if (i==arr.length) {
            return -1;
        }
        if(arr[i]==key){
            return i;
        }
        return findIndex(arr, key, i+1);
    }
    public static int findIndexLast(int[] arr, int key){
        return findIndexLast(arr, key, arr.length-1);
    }
    private static int findIndexLast(int[] arr, int key, int i){
        if (i==-1) {
            return -1;
        }
        if(arr[i]==key){
            return i;
        }
        return findIndex(arr, key, i-1);
    }
    public static boolean isPresent(int[] arr, int key){
        int isPresent = findIndex(arr, key, 0);
        return isPresent != -1;
    }

    public static ArrayList<Integer> find(int[] arr, int key){
        ArrayList<Integer> list = new ArrayList<>();
        return find(arr, key, list, 0);
    } 
    private static ArrayList<Integer> find(int[] arr, int key, ArrayList<Integer> list, int i){
        if (i==arr.length) {
            return list;
        }
        if(arr[i]==key){
            list.add(i);
        }
        return find(arr, key, list, i+1);
    }
    public static ArrayList<Integer> find2(int[] arr, int key){
        return find2(arr, key, 0);
    }
    private static ArrayList<Integer> find2(int[] arr, int key, int i){
        ArrayList<Integer> list = new ArrayList<>();
        if (i==arr.length) {
            return list;
        }
        if(arr[i]==key){
            list.add(i);
        }
        ArrayList<Integer> ansFromBelowCalls = find2(arr, key, i);
        list.addAll(ansFromBelowCalls);
        return list;
    }
    
    public static void main(String[] args) {
        
        int[] arr  = {10,30,40,50,60,70};
        int[] arr2  = {10,30,40,50,60,50,70};
        System.out.println(isSorted(arr));
        System.out.println(isSorted(arr2));

        System.out.println(findIndex(arr2, 50));
        System.out.println(isPresent(arr2, 50));
        System.out.println(find(arr2, 50));

    }
}
