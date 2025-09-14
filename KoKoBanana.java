 import java.util.*;

public class KoKoBanana {

    // 1. Find maximum element in array (largest pile)
    // Max eating speed can't be more than this
    public static int MaxEle(int arr[]) {
        Arrays.sort(arr);
        return arr[arr.length - 1];
    }

    // 2. Check how many hours Koko needs if eating speed = mid
    // Formula: hours for one pile = ceil(pile / speed)
    public static int isPossible(int arr[], int mid) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            // use Math.ceil to round up, since partial pile takes full hour
            sum += Math.ceil((float)arr[i] / mid); 
        }
        return sum; // total hours required
    }

    // 3. Binary Search to find minimum eating speed
    public static int KoKoBanana(int arr[], int h) {
        int left = 1;             // min possible speed
        int right = MaxEle(arr);  // max possible speed
        int ans = Integer.MAX_VALUE;

        while (left <= right) {
            int mid = left + (right - left) / 2; // try middle speed

            if (isPossible(arr, mid) <= h) { // if can finish in h hours
                ans = Math.min(mid, ans);   // store possible answer
                right = mid - 1;            // try smaller speed
            } else {
                left = mid + 1;             // need faster speed
            }
        }
        return ans; // minimum speed found
    }

    public static void main(String[] args) {
        int arr[] = {30, 11, 23, 4, 20};
        int h = 5;
        System.out.println(KoKoBanana(arr, h));  
    }
}
