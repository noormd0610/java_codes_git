 public class FindEleInRotatedArr1 {

    // 🔹 Search target in rotated sorted array
    public static int FindEleInRotatedArr(int arr[], int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2; // avoid overflow

            // ✅ Case 1: Target found
            if (arr[mid] == target) {
                return mid;
            }

            // ✅ Case 2: Left half is sorted
            else if (arr[left] <= arr[mid]) {
                // Check if target lies in left sorted range
                if (arr[left] <= target && target < arr[mid]) {
                    right = mid - 1;  // shrink search to left half
                } else {
                    left = mid + 1;   // target not in left → go right
                }
            }

            // ✅ Case 3: Right half is sorted
            else {
                // Check if target lies in right sorted range
                if (arr[mid] < target && target <= arr[right]) {
                    left = mid + 1;   // shrink search to right half
                } else {
                    right = mid - 1;  // target not in right → go left
                }
            }
        }

        return -1; // target not found
    }

    public static void main(String[] args) {
        int arr[] = {11, 12, 15, 18, 2, 5, 6, 8};
        int target = 8;

        // Output → index of target element (7 in this case)
        System.out.println(FindEleInRotatedArr(arr, target));
    }
}
