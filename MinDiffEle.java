
public class MinDiffEle {

    public static int MinDiff(int arr[], int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left);
            if (arr[mid] == target) {
                return arr[mid];
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
    return (Math.abs(arr[left] - target) < Math.abs(arr[right] - target)) ? arr[left] : arr[right];
    }

    public static void main(String[] args) {
        int arr[] = {1, 3, 8, 10, 15};
        int target = 9;
        System.out.println(MinDiff(arr, target));
    }
}
