import java.util.HashSet;
import java.util.Set;

public class hashques {

    public static boolean containsDuplicates(int[] arr){
        Set<Integer> set = new HashSet<>();
        for(int i : arr){
            if(set.contains(i)){
                return true;
            }
            set.add(i);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr1 = {10,5,4,6,7,10};
        int[] arr2 = {10,5,4,6,7};
        System.out.println(containsDuplicates(arr1));
        System.out.println(containsDuplicates(arr2));
    }
    
}
