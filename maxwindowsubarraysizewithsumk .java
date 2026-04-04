 import java.util.*;

public class PrefixAndHashMap {

    // Function to find maximum window (subarray) size with sum = k
    public static int MaxWindowSize(int arr[], int k) {
        // Map will store: prefixSum -> first index where it appeared
        Map<Integer, Integer> map = new HashMap<>();

        // Base case: prefix sum 0 at index -1
        map.put(0, -1);

        int max = 0;   // store maximum subarray length
        int sum = 0;   // running prefix sum

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];   // step1: update prefix sum

            int target = sum - k;   // step2: check if (prefix - k) exists

            // step3: if found, then subarray between (map.get(target)+1 ... i) has sum = k
            if (map.containsKey(target)) {
                int len = i - map.get(target); // length of subarray
                max = Math.max(len, max);      // update max length
            }

            // step4: store current sum if not already stored
            // we store only first occurrence (earliest index) for max length
            if (!map.containsKey(sum)) {
                map.put(sum, i);
            }
        }

        return max;  // final answer
    }

    public static void main(String args[]) {
        int arr[] = {1, 2, 3, -2, 5};
        int k = 5;

        // Output -> 4 (subarray: [2, 3, -2, 5])
        System.out.println(MaxWindowSize(arr, k));
    }
}
