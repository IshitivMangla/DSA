public class sort{

    public static void bubbleSort(int[] arr){
        int n = arr.length;
        boolean isSwapped;
        for(int i=0; i<n-1; i++){
            isSwapped = false;
            for(int j=0; j<n-1-i; j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    isSwapped = true;
                }
            }
            if(isSwapped==false){break;}
        }
    }

    public static void insertionSort(int[] arr){
        int n = arr.length;
        for(int i = 1; i<n; i++){
            int temp = arr[i];
            int j = i-1;
            while(j>=0 && arr[j]>temp){
                arr[j+1] = arr[j];
                j=j-1;
            }
            arr[j+1] = temp;
        }
    }

    public static void selectionSort(int arr[]){
        int n = arr.length;
        for(int i = 0; i<n-1; i++){
            int min = i;
            for(int j = i+1; j<n; j++){
                if(arr[j]<min){
                    j=min;
                }
            }
            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }
    }

    public static void mergeSort(int[] arr){
        int[] temp = new int[arr.length];
        int low = 0;
        int high = arr.length-1;
        mergeSort(arr, temp, low, high);
        // return sortedArr;
    }

    public static void mergeSort(int[] arr, int[] temp, int low, int high){
        if(low<high){
            int mid = low + (high-low)/2;
            mergeSort(arr, temp, low, mid);
            mergeSort(arr, temp, mid+1, high);
            mergeSortedArr(arr, temp);
        }
    }

    public static int[] mergeSortedArr(int[] arr1, int[] arr2){
        int n = arr1.length;
        int m = arr2.length;
        int[] result = new int[m+n];
        int i=0; int j=0; int k=0;
        while(i<n && i<m){
            if(arr1[i]<arr2[j]){
                result[k] = arr1[i];
                i++;
            }
            else{
                result[k] = arr2[j];
                j++;
            }
            k++;
        }
        while(i<n){
            result[k] = arr1[i];
            i++; k++;
        }
        while(j<m){
            result[k] = arr2[j];
            j++; k++;
        }
        return result;
    }

    // public static int[] quickSort(int[] arr, int low, int high){
    //     if (arr.length <= 1) {
    //         return arr;
    //     }
    //     int[] leftArr = new int[arr.length];
    //     int[] midArr = new int[arr.length];
    //     int[] rightArr = new int[arr.length];
    //     int left = 0;
    //     int mid = 0;
    //     int right = 0;
    //     int pivot = arr[arr.length-1];
    //     for(int a: arr){
    //         if(a>pivot){
    //             rightArr[right] = a;
    //             right++;
    //         }
    //         else if(a==pivot){
    //             midArr[mid] = a;
    //             mid++;
    //         }
    //         else{
    //             leftArr[left] = a;
    //             left++;
    //         }
    //     }
    // }
    

    public static int partition(int[] arr, int low, int high){
        int pivot = arr[high];
        int i = low;
        int j = low;
        while(i<=high){
            if(arr[i]<=pivot){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
            i++;
        }
        return j-1;
    }
    public static void quickSort(int[] arr, int low, int high){
        if(low<high){
            int p = partition(arr, low, high);
            quickSort(arr, low, p-1);
            quickSort(arr, p+1, high);
        }
    }
    public static void quickSort(int[] arr){
        int low = 0;
        int high = arr.length-1;
        quickSort(arr, low, high);
    }
    public static int[] sortedSquare(int[] arr){
        int n = arr.length;
        int[] result = new int[n];
        int i = 0; int j = n-1;
        for(int k = n-1; k>=0; k--){
            if(Math.abs(arr[i])>Math.abs(arr[j])){
                result[k] = arr[i]*arr[i];
                i++;
                k++;
            }
            else{
                result[k] = arr[j]*arr[j];
                j--;
                k++;
            }
        }
        return result;
    }
    public static void arrangeMinMax(int[] arr){
        int maxIdx = arr.length-1;
        int minIdx = 0;
        int max = arr[maxIdx]+1;
        for(int i=0; i<arr.length; i++){
            if(i%2==0){
                arr[i] = arr[i]+(arr[maxIdx]%max)*max;
                maxIdx++;
            }
            else{
                arr[i] = arr[i]+(arr[minIdx]%max)*max;
                minIdx++;
            }
        }
        for(int i=0; i<arr.length; i++){
            arr[i] = arr[i]/max;
        }
    }

    public static void printArr(int[] arr){
        for(int i: arr){
            System.out.print(i+" ");
        }
    }
    public static void main(String[] args) {
        int[] arr = {10,30,60,40,100,70,90,20,80,50};
        quickSort(arr);
        printArr(arr);
    }
}

