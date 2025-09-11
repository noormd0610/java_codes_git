
public class MinDiff {

    public static int MinDiff(int arr[], int target) {
        int left = 0;
        int right = arr.length - 1;
        int diff = arr[0];
        while (left <= right) {

            int mid = left + (right - left) / 2;
            if (Math.abs(arr[mid] - target) < Math.abs(diff - target)) {
                diff = arr[mid];
            }
            if (arr[mid] == target) {
                return arr[mid];
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return diff;
    }

    public static void main(String[] args) {
        int arr[] = {1, 3, 8, 10, 15};
        int target = 9;
        System.out.println(MinDiff(arr, target));
    }
}
