 public class MergeSort {

    public static void PrintArr(int arr[]) {
        // Print the array after sorting
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void Merge(int arr[], int si, int mid, int ei) {
        // Create a temporary array to store merged result (size = ei-si+1)
        int temp[] = new int[ei - si + 1];

        // Two pointers: 
        // i → start index of left subarray
        // j → start index of right subarray
        int i = si;  
        int j = mid + 1;  
        int k = 0;    // pointer for temp array

        // Compare elements from both subarrays and store smaller one into temp[]
        while (i <= mid && j <= ei) {
            if (arr[i] < arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        // Copy remaining elements of left subarray (if any)
        while (i <= mid) {
            temp[k] = arr[i];
            i++;
            k++;
        }

        // Copy remaining elements of right subarray (if any)
        while (j <= ei) {
            temp[k] = arr[j];
            j++;
            k++;
        }

        // Copy sorted temp[] back into original array arr[]
        i = si;
        for (k = 0; k < temp.length; k++) {
            arr[i] = temp[k];
            i++;
        }
    }

    public static void MergeSort(int arr[], int si, int ei) {
        // Base case: if there is only one element, return
        if (si == ei) {
            return;
        }

        // Find mid index to divide array into 2 halves
        int mid = si + (ei - si) / 2;

        // Recursive calls (DFS style):
        // 1. Sort left half
        MergeSort(arr, si, mid);  
        // 2. Sort right half
        MergeSort(arr, mid + 1, ei);  

        // Merge both sorted halves
        Merge(arr, si, mid, ei);
    }

    public static void main(String[] args) {
        // Example array
        int arr[] = {6, 3, 9, 5, 2, 8};
        int n = arr.length;

        // Apply MergeSort on the whole array
        MergeSort(arr, 0, n - 1);

        // Print sorted array
        PrintArr(arr);
    }
}
