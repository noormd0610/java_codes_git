
public class FindSqrt {

    public static boolean isPossible(int i, int n) {

        if (i * i <= n) {
            return true;
        } else {
            return false;
        }
    }

    public static int FindSqrt(int n) {
        int left = 1;
        int right = n;
        int ans = 1;
        while (left <= right) {

            //mid
            int mid = left + (right - left) / 2;

            if (isPossible(mid, n)) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int n = 12;
        System.out.println(FindSqrt(n));
    }

}
