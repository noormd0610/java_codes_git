
import java.util.*;  // import List, ArrayList, etc. from java.util

public class SlidingWindowP1 {

    // Function to print elements of a List
    public static void printArr(List<Integer> Arr) {
        for (int i = 0; i < Arr.size(); i++) {
            System.out.print(Arr.get(i) + " ");  // access element at index i
        }
    }

    // Function to find first negative number in every window of size k
    public static List<Integer> FirstNegWind(int arr[], int k) {
        int left = 0;                       // start of the window
        int right = 0;                      // end of the window
        List<Integer> NegIdx = new ArrayList<>(); // store indices of negative numbers
        List<Integer> Result = new ArrayList<>(); // store final output

        while (right < arr.length) {        // slide window till end
            // If current element is negative, store its index
            if (arr[right] < 0) {
                NegIdx.add(right);          // track negative indices for current window
            }

            // When window reaches size k
            if (right - left + 1 == k) {
                // Calculate / add first negative to result
                if (NegIdx.isEmpty()) {    // no negative in window
                    Result.add(0);
                } else {                   // first negative = first in NegIdx
                    Result.add(arr[NegIdx.get(0)]);
                }

                // Slide window: remove index if it's leaving the window
                if (!NegIdx.isEmpty() && NegIdx.get(0) == left) {
                    NegIdx.remove(0);     // remove from front as window moves
                }
                left++;                    // shrink window from left
            }

            right++;                       // expand window to the right
        }
        return Result;                      // return all first negatives
    }

    public static void main(String[] args) {
        int arr[] = {12, -1, -7, 8, -15, 30, 16, 12};
        printArr(FirstNegWind(arr, 3));     // call function and print result
    }
}
