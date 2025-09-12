
public class PeakEle {

    public static int PeakEle(int arr[]) {

        int left = 1;
        int right = arr.length - 2;

        if (arr[0] > arr[1]) {
            return 0;
        } else if (arr[arr.length - 1] > arr[arr.length - 2]) {
            return arr.length - 1;
        }

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if ((arr[mid] > arr[mid + 1]) && (arr[mid] > arr[mid - 1])) {
                return mid;
            } else if (arr[mid - 1] > arr[mid]) {
                right = mid - 1;
            } else if (arr[mid + 1] > arr[mid]) {
                left = mid + 1;
            }

        }
        return -1;
    }

    public static void main(String[] args) {
        int arr[] = {1,5,1,2,1};
        System.out.println(PeakEle(arr));
    }
}
