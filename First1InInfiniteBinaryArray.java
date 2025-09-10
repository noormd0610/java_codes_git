
public class First1InInfiniteBinaryArray {

    public static int BinarySearch(int arr[], int left, int right, int target) {
        int res=-1;
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
               res=mid;
               right=mid-1;
            } else if (arr[mid] < target) {
                left = mid + 1;
            }
        }

        return res;
    }

    public static int First1BinarySortedInfiniteArr(int arr[], int target) {
        int left = 0;
        int right = 1;

        while (arr[right] < target) {
            left = right;
            right *= 2;
        }
       return BinarySearch(arr, left, right, target);

    }

    public static void main(String[] args) {
        int arr[] = {0, 0, 0, 0, 0,0, 1, 1, 1, 1, 1};
        int target = 1;
        System.out.println(First1BinarySortedInfiniteArr(arr, target));
    }
}
