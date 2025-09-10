
public class CeilEleSortedArr {

    public static int CeilEleSortedArr(int arr[], int ceil) {
        int left = 0;
        int right = arr.length - 1;
        int res = -1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (arr[mid] == ceil) {
                return arr[mid];
            }

            if (arr[mid] < ceil) {
                left = mid + 1;
            } else if (arr[mid] > ceil) {
                res = arr[mid];
                right = mid - 1;
            }

        }
        return res;
    }

    public static void main(String[] args) {
        int arr[] = {4, 5, 8, 10, 12, 14};
        int ceil = 13;
        System.out.println(CeilEleSortedArr(arr, ceil));
     }
}
