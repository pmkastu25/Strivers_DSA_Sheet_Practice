import java.util.ArrayList;

public class sorting {
    public static void printArr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }

    public static void bubbleSort(int arr[]){
        // int n = arr.length;

        // for(int i=0; i<n; i++){
        //     int didSwap = 0;
        //     for(int j=0; j<n-i-1; j++){
        //         if(arr[j] > arr[j+1]){
        //             int temp = arr[j+1];
        //             arr[j+1] = arr[j];
        //             arr[j] = temp;

        //             didSwap = 1;
        //         }
        //     }
        //     if(didSwap == 0){
        //         break;
        //     }
        // }

        int n = arr.length;

        for(int i=n-1; i>=1; i--){
            int didSwap = 0;
            for(int j=0; j<=i-1; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j+1];
                    arr[j+1] = arr[j];
                    arr[j] = temp;

                    didSwap = 1;
                }
            }
            if(didSwap == 0){
                break;
            }
        }
    }
    public static void selectionSort(int arr[]){
        int n = arr.length;

        for(int i=0; i<n-1; i++){
            int minIdx = i;
            for(int j=i+1; j<n; j++){
                if(arr[j] < arr[minIdx]){
                    minIdx = j;
                }

                int temp = arr[i];
                arr[i] = arr[minIdx];
                arr[minIdx] = temp;
            }
        }
    }

    public static void insertionSort(int arr[]){
        int n = arr.length;

        for(int i=0; i<n; i++){
            int j = i;
            while(j > 0 && arr[j-1] > arr[j]){
               int temp = arr[j-1];
               arr[j-1] = arr[j];
               arr[j] = temp;
               
               j--;
            }
        }
    }

    public static void merge(int arr[], int low, int mid, int high){
        ArrayList<Integer> temp = new ArrayList<>();
        int left = low;
        int right = mid+1;

        while((left <= mid) && (right <= high)){
            if(arr[left] <= arr[right]){
                temp.add(arr[left]);
                left++;
            } else {
                temp.add(arr[right]);
                right++;
            }
        }

        while(left <= mid){
            temp.add(arr[left]);
            left++;
        }

        while(right <= high){
            temp.add(arr[right]);
            right++;
        }

        for(int i=low; i<=high; i++){
            arr[i] = temp.get(i-low);
        }
    }

    public static void mergeSort(int arr[], int low, int high){
        if(low >= high) return;
        int mid = (low + high)/2;
        mergeSort(arr, low, mid);
        mergeSort(arr, mid+1, high);
        merge(arr, low, mid, high);
    }

    public static int partitionIndex(int arr[], int low, int high){
        int pivot = arr[low]; //first element
        int i = low;
        int j = high;

        while(i < j){
            while((arr[i] <= pivot) && (i <= high)){   //Check for greater element than Pivot
                i++;
            }

            while((arr[j] > pivot) && (j >= low)){    //Check for smaller element than Pivot
                j--;
            }

            //Swap Smaller and Greater Element such that we get(smaller)(pivot)(greater)
            if(j > i){
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }

        //At this point we have j = pivot_index 
        //Swap Pivot and first element;
        int temp = arr[low]; 
        arr[low] = arr[j];
        arr[j] = temp;

        return j; //return partion_idx
    }

    public static void quickSort(int arr[], int low, int high){
        if(low < high){
            int p_Index = partitionIndex(arr, low, high); //Return Pivot_index after arranging elements as (smaller) (pivot) (Greater)
            quickSort(arr, low, p_Index-1);
            quickSort(arr, p_Index+1, high);
        }
    }

    public static void main(String[] args){
        //Sorting 1
        int arr[] = {2,7,5,6};
        bubbleSort(arr);
        printArr(arr);

        System.out.println();

        int arr1[] = {3,1,7,4};
        selectionSort(arr1);
        printArr(arr1);

         System.out.println();

        int arr2[] = {5, 4, 3, 2, 1};
        insertionSort(arr2);
        printArr(arr2);

        System.out.println();

        //Sorting 2
        int arr3[] = {3,2,4,1,6,7,8};
        mergeSort(arr3, 0, arr3.length-1);
        printArr(arr3);

        System.out.println();

        int arr4[] = {1,3,5,2,5,6,4,3};
        quickSort(arr4, 0, arr4.length-1);
        printArr(arr4);
    }
}
