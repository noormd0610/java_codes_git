
public class RecursionBasics {
    public static void printDec(int n) {

    //1️⃣ Base case 
        if (n == 1) {
            System.out.print(n);
            return;
        }

   // 2️⃣ Current work
        System.out.print(n + " ");

    //3️⃣ Recursive call
        printDec(n - 1);

    }
    public static void printInc(int n) {

        // 1️⃣ Base case  
        if (n == 1) {
            System.out.print(n + " ");
            return;
        }

        // 3️⃣ Recursive call  
        printInc(n - 1);

        // 2️⃣ Current work → happens after recursion (post-order)
        System.out.print(n + " ");
    }

    public static void main(String args[]) {
        int n = 5;
       printInc(n);
       printDec(n);
    }
}
