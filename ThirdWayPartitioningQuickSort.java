
public class ThirdWayPartitioningQuickSort {

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void DutchQS(int arr[], int si, int ei) {
        //base case
        if (si >= ei) {
            return;
        }

        int bound[] = DutchQuick3ways(arr, si, ei);  //partition

        int lt = bound[0];
        int gt = bound[1];
        //leftarr
        DutchQS(arr, si, lt - 1);   

        //rightarr
        DutchQS(arr, gt + 1, ei);
    }

    public static int[] DutchQuick3ways(int arr[], int si, int ei) {
        int pivotEle = arr[ei];
        int low = si;
        int mid = si;
        int high = ei;
        while (mid <= high) {

            if (arr[mid] < pivotEle) {
                //swap
                int temp = arr[low];
                arr[low] = arr[mid];
                arr[mid] = temp;
                mid++;
                low++;
            } else if (arr[mid] == pivotEle) {
                mid++;
            } else {
                int temp = arr[mid];
                arr[mid] = arr[high];
                arr[high] = temp;
                high--;
            }
        }
        return (new int[]{low, high});
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 3, 5, 3};
        DutchQS(arr, 0, arr.length - 1);
        printArr(arr);
    }
}
