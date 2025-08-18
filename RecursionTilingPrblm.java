public class RecursionTilingPrblm{
    public static int TilingPrblm(int n){
        //base case
        if(n==1||n==0){
            return 1;
        } 
        //recursive func call
        int fnm1=TilingPrblm(n-1);
        int fnm2=TilingPrblm(n-2);
        return fnm1+fnm2;
    }
    public static void main(String args[]){
       int n=4;
   System.out.println(TilingPrblm(n));
   
    }
}