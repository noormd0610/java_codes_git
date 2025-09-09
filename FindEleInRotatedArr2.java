 public class FindEleInRotatedArr2 {

    // 🔹 Step 1: Find the index of the minimum element (pivot)
    public static int FinMinEleIdx(int arr[]) {
        int n = arr.length;
        int left = 0;
        int right = n - 1;

        // Case 1: Only one element
        if (left == right) {
            return left;     
        }
        // Case 2: Array not rotated (already sorted)
        if (arr[left] <= arr[right]) {
            return left; 
        }

        // Case 3: Use binary search to find pivot (minimum element)
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int prev = (mid + n - 1) % n;   // previous element (circular)
            int next = (mid + 1) % n;       // next element (circular)

            // If mid is smaller than both neighbors → pivot found
            if (arr[mid] <= arr[prev] && arr[mid] <= arr[next]) {
                return mid;
            } 
            // If left half is sorted → pivot must be on right side
            else if (arr[0] <= arr[mid]) {
                left = mid + 1;
            } 
            // Else, right half is sorted → pivot must be on left side
            else if (arr[mid] <= arr[right]) {
                right = mid - 1;
            }
        }
        return -1; // should never reach here
    }

    // 🔹 Step 2: Normal Binary Search in a sorted range
    public static int BinarySearch(int arr[], int left, int right, int target) {
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid; // element found
            } else if (arr[mid] < target) {
                left = mid + 1; // search right half
            } else {
                right = mid - 1; // search left half
            }
        }
        return -1; // element not found
    }

    // 🔹 Step 3: Find target in rotated sorted array
    public static int findTargetEleInRotated(int arr[], int target) {
        // 1. Find pivot index
        int minEleIdx = FinMinEleIdx(arr);

        // 2. Search in left half [0..pivot-1]
        int res1 = BinarySearch(arr, 0, minEleIdx - 1, target);

        // If found in left half → return immediately
        if (res1 != -1) return res1;

        // 3. Else search in right half [pivot..n-1]
        return BinarySearch(arr, minEleIdx, arr.length - 1, target);
    }

    // 🔹 Driver code
    public static void main(String[] args) {
        int arr[] = {11, 12, 15, 18, 2, 5, 6, 8};
        int target = 8;

        // Output → index of target element
        System.out.println(findTargetEleInRotated(arr, target)); // 7
    }
}
