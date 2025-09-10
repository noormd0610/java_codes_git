
public class FindEleInsortedInfiniteArr {

    public static int BinarySearch(int arr[], int left, int right, int target) {
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    public static int FindEleInsortedInfiniteArr(int arr[], int target) {
        int left = 0;
        int right = 1;
        while (arr[right] < target) {
            left = right;
            right *= 2;
        }
        return BinarySearch(arr, left, right, target);
    }

    public static void main(String[] args) {
        int arr[] = {2, 4, 6, 8, 10};//assume this is a infinite arr
        int target = 8;
        System.out.println(FindEleInsortedInfiniteArr(arr, target));
    }
}
