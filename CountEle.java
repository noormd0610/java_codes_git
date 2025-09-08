
public class CountEle {

    public static int FirstOccurenceBSearch(int arr[], int target) {
        int res = -1;
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                res = mid;
                right = mid - 1;
            } else if (arr[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return res;
    }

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

    public static int CountElementInSortedArr(int arr[], int target) {
        int leftIdx = FirstOccurenceBSearch(arr, target);
        int rightIdx = LastOccurenceBinaryS(arr, target);
        int totalLength = rightIdx - leftIdx + 1;
        return totalLength;
    }

    public static void main(String[] args) {
        int arr[] = {2, 4, 10,10, 10, 10, 18, 20};
        int target = 10;
        System.out.println(CountElementInSortedArr(arr, target));

    }
}
