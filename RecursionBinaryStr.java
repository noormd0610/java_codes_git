
public class RecursionBinaryStr {

    public static void BinaryStrConsectiveOnes(int n, String str, int prevEle) {
        //base case
        if (n == 0) {
            System.out.println(str);
            return;
        }
        //work
        BinaryStrConsectiveOnes(n - 1, str + "0", 0);
        if (prevEle == 0) {
            BinaryStrConsectiveOnes(n - 1, str + "1", 1);
        }
    }

    public static void main(String[] args) {
        int n = 2;
        String str = new String("");
        BinaryStrConsectiveOnes(n, str, 0);
    }
}
