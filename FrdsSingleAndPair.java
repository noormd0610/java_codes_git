
public class FrdsSingleAndPair {

    public static int FrdsSingleAndPairs(int n) {
        //base case 
        if (n == 1 || n == 2) {
            return n;
        }

        int fnm1 = FrdsSingleAndPairs(n - 1);
        int fnm2 = FrdsSingleAndPairs(n - 2);
        int pairWays = fnm2 * (n - 1);
        int totalWays = fnm1 + pairWays;
        return totalWays;
    }

    public static void main(String[] args) {
        int n = 3;
        System.out.println(FrdsSingleAndPairs(n));
    }
}
