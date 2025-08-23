 public class QuickSort {

    // Utility function to print array
    public static void PrintArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    // QuickSort function: sorts arr[si..ei]
    public static void QuickSort(int arr[], int si, int ei) {
        // Base case: if single element or invalid range, stop recursion
        if (si >= ei) {
            return;
        }

        // Partition the array → place pivot in correct position
        // and return its index
        int PIdx = Partition(arr, si, ei);

        // Recursively sort left part (before pivot)
        QuickSort(arr, si, PIdx - 1);

        // Recursively sort right part (after pivot)
        QuickSort(arr, PIdx + 1, ei);
    }

    // Partition function (Lomuto method)
    public static int Partition(int arr[], int si, int ei) {
        int pivotEle = arr[ei];  // choose last element as pivot
        int i = si - 1;          // i = boundary of smaller elements

        // Traverse array from si to ei-1
        for (int j = si; j < ei; j++) {
            if (arr[j] <= pivotEle) {
                i++; // expand smaller elements boundary
                // Swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // After loop, put pivot in its correct place
        i++;
        arr[ei] = arr[i];
        arr[i] = pivotEle;

        // Return pivot index
        return i;
    }

    public static void main(String[] args) {
        int arr[] = {5, 7, 2, 6, 8, 1};

        // Call QuickSort on full array
        QuickSort(arr, 0, arr.length - 1);

        // Print sorted array
        PrintArr(arr);
    }
}
