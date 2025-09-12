
public class SearchInBitonicArr {


    //finding peakEle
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

    //Acending order BS
    public static int AceBS(int arr[], int target, int left, int right) {

        while (left <= right) {

            //mid
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;

            } else if (arr[mid] > target) {
                right = mid - 1;
            }
        }
        return -1;
    }

        //Decending order BS

    public static int DecBS(int arr[], int target, int left, int right) {

        while (left <= right) {

            //mid
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                right = mid - 1;
            } else if (arr[mid] > target) {
                left = mid + 1;
            }
        }
        return -1;
    }

    public static int BitonicArr(int arr[], int target) {
        int peak = PeakEle(arr);
        int AcendingBS = AceBS(arr, target, 0, peak);
        int DecendingBs = DecBS(arr, target, peak + 1, arr.length - 1);
        if (AcendingBS != -1) {
            return AcendingBS;
        }
        return DecendingBs;
    }

    public static void main(String[] args) {
        int arr[] = {1, 3, 8, 12, 4, 2};
        int target = 2;
        System.out.println(BitonicArr(arr, target));
    }
}
