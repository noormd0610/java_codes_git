
public class SlidingWinVar {

    public static int maxWindowSize(int arr[], int k) {
        int left = 0;
        int right = 0;
        int sum = 0;
        int max = Integer.MIN_VALUE;

        while (right < arr.length) {
            //step1
            sum += arr[right];

            if (sum > k) {
                while (sum > k && left<=right) {
                    sum -= arr[left];
                    left++;
                }
            }  
             if (sum == k) {
                max = Math.max(max, (right - left + 1));

            }

            right++;
        }
        return max;
    }

    public static void main(String[] args) {
        int arr[] = {4, 1,1,1,2,3,5};
        int k = 5;
        System.out.println(maxWindowSize(arr, k));
    }

}
