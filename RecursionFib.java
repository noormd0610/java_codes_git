
public class RecursionFib {
    //Fibonacci Number

    public static int fib(int n) {
        //base case
        if (n == 0 || n == 1) {
            return n;
        }
        //recursive func call-1
        int f1 = fib(n - 1);
        //recursive func call-2
        int f2 = fib(n - 2);

        // Curr work
        return f1 + f2;

    }

    public static void main(String[] args) {
        int n = 3;
        System.out.println(fib(n));
    }
}
