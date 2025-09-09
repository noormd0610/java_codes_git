
public class CountRotatedEle {

    public static int CountRotatedEle(int arr[]) {
        int n = arr.length;
        int left = 0;
        int right = n - 1;

        if (left == right) {
            return left;     // single element
        }
        if (arr[left] <= arr[right]) {
            return left; // array already sorted (no rotation)
        }

        while (left <= right) {

            int mid = left + (right - left) / 2;
            int prev = (mid + n - 1) % n;
            int next = (mid + 1) % n;

            if (arr[mid] <= arr[prev] && arr[mid] <= arr[next]) {
                return mid;
            } else if (arr[0] <= arr[mid]) {
                 left = mid + 1;
            } else if (arr[mid] <= arr[right]) {
                right = mid - 1;
            }

        }
        return -1;
    }

    public static void main(String[] args) {
        int arr[] = {11, 12, 15, 18, 2, 5, 6, 8};
        System.out.println(CountRotatedEle(arr));
    }
}
