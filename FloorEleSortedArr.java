
public class FloorEleSortedArr {

    public static int FloorEleSortedArr(int arr[], int floor) {
        int left = 0;
        int right = arr.length - 1;
        int res = -1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (arr[mid] == floor) {
                return arr[mid];
            }

            if (arr[mid] < floor) {
                res = arr[mid];
                left = mid + 1;
            } else if (arr[mid] > floor) {
                right = mid - 1;
            }

        }
        return res;
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 8, 10};
        int floor = 5;
        System.out.println(FloorEleSortedArr(arr, floor));

    }
}
