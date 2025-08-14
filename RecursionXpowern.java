
public class RecursionXpowern {

    public static int XPow(int x, int n) {

        //base case
        if (n == 0) {
            return 1;
        }

        //recursive func call
        int val = XPow(x, n - 1);

        //curr work
        return x * val;
    }

    public static void main(String[] args) {
        int x = 2;
        int n = 3;
        System.out.println(XPow(x, n));
    }
}
