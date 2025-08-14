
public class RecursionCheckSortArr {

    public static boolean isSort(int arr[], int i) {

        //base class
        if (i == arr.length - 1) {
            return true;
        }

        //work
        if (arr[i] > arr[i + 1]) {
            return false;
        }
         
        return isSort(arr, i+1);
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};
        int i = 0;
        System.out.println(isSort(arr, i));
    }
}
