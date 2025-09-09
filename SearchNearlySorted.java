 public class SearchNearlySorted {

    // 🔹 Search in nearly sorted array (element can be at i, i-1, or i+1)
    public static int SearchNearlySorted(int arr[], int target) {
        int n = arr.length;
        int left = 0, right = n - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            // ✅ Check mid, mid-1, mid+1 (only valid indices)
            if (arr[mid] == target) return mid;
            if (mid - 1 >= left && arr[mid - 1] == target) return mid - 1;
            if (mid + 1 <= right && arr[mid + 1] == target) return mid + 1;

            // ✅ If target is bigger → move right (skip 2 elements)
            if (arr[mid] < target) {
                left = mid + 2;
            }
            // ✅ If target is smaller → move left (skip 2 elements)
            else {
                right = mid - 2;
            }
        }
        return -1; // not found
    }

    public static void main(String[] args) {
        int arr[] = {5, 10, 30, 20, 40};
        int target = 20;
        System.out.println(SearchNearlySorted(arr, target)); 
    }
}
