
public class BinarySearch2 {

    public static int LastOccurenceBinaryS(int arr[], int target) {
        int left = 0;
        int right = arr.length - 1;
        int res = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                res = mid;
                left = mid + 1; //go right side(last occurence)
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int arr[] = {2, 4, 10, 10, 10, 18, 20};
        int target = 10;
        System.out.println(LastOccurenceBinaryS(arr, target));
    }
}
