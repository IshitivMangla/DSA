public class search {

    public static int linearSearch(int[] arr, int key){
        for(int i=0; i<arr.length; i++){
            if(arr[i]==key){
                return i;
            }
        }
        return -1;
    }

    public static int binarySearch(int arr[], int key){
        int min = 0;
        int max = arr.length - 1;
        while(max>=min){
            int mid=(max+min)/2;
            if(key==arr[mid]){
                return mid;
            }
            else if(key<arr[mid]){
                max = mid-1;
            }
            else{
                min = mid+1;
            }
        }
        return -1;
    }

    public static int insertPost(int[] arr, int key){
        int pos=-1;
        int i = 0;
        while(key>=arr[i] && i!=arr.length-1){
            pos++;
            i++;
        }
        return pos;
    }

    public static int insertPost2(int arr[], int key){
        int min = 0;
        int max = arr.length - 1;
        while(max>=min){
            int mid=(max+min)/2;
            if(key==arr[mid]){
                return mid;
            }
            else if(key<arr[mid]){
                max = mid-1;
            }
            else{
                min = mid+1;
            }
        }
        return min;
    }

    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50,60,70,80,90,100};
        int idx1 = linearSearch(arr, 80);
        int idx2 = binarySearch(arr, 80);
        int insertposition = insertPost(arr, 30);
        System.out.println(idx1);
        System.out.println(idx2);
        System.out.println(insertposition);
    }
}