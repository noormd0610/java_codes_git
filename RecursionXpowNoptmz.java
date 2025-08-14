
public class RecursionXpowNoptmz {

    public static int xPowNoptmz(int x, int n) {
        //base case
        if(n==0){
            return 1;
        }

        //recursive func call
        int halfPow=xPowNoptmz(x, n/2);

        //work
        int halfPowSqr=halfPow*halfPow;
        
        // n is odd
        if(n%2!=0){
            return x*halfPowSqr;
        }

        return halfPowSqr;
    }

    public static void main(String[] args) {
        int n = 5;
        int x = 3;
        System.out.println(xPowNoptmz(x, n));
    }
}
