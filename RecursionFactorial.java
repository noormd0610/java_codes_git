
public class RecursionFactorial {

    //my approach
    // public static void rcFact(int n, int fact) {

    //     //base
    //     if(n==0){
    //         System.out.println("Factorial is = 1");
    //         return;
    //     }
    //     else if (n == 1) {
    //         System.out.println("Factorial is = " + n * fact);
    //         return;
    //     }
    //     //curr work
    //     fact = n * fact;
    //     //recursion func
    //     rcFact(n - 1, fact);
    // }

    //mam-shardha approach
    public static int rcFactorial(int n) {
        //base case
        if(n==0){
            return 1;
        }
        //recursion  func call
        int rtn=rcFactorial(n-1);
        int fact=rtn*n;
        return fact;
    }

    public static void main(String[] args) {
        // int n = 0;
        //int fact = 1;
        //rcFact(n, fact);

        int n = 3;
        System.out.println(rcFactorial(n));
    }
}
