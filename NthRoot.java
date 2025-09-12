
public class NthRoot{

    public static int isPossible(int mid, int n, int m) {
        //return 1---> equal to m
        //return -0--> lessthan to m
        //return 2---> greatherthan to m

        long ans = 1;
        for (int i = 1; i <= n; i++) {
            ans = ans * mid;
            if (ans > m) {
                return 2;
            }
        }
        if(ans==m) return 1;
        return 0;

    }

    public static int NthRoot(int n, int m) {

        int left = 0;
        int right = m;

        while (left <= right) {

            //mid
            int mid = left + (right - left) / 2;

            if (isPossible(mid, n, m)==1) {
                return mid;
            } else if (isPossible(mid, n, m)==2) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int n = 3;
        int m = 8;
        System.out.println(NthRoot(n, m));
    }

}
