
public class subStringRecursion {

    public static void subString(String str, String ans, int i) {
//base case
        if (i == str.length()) {
            if (ans.length() == 0) {
                System.out.println("Empty");
            } else {
                System.out.println(ans);
            }
            return;
        }

        //kaam
        //yes
        subString(str, ans + str.charAt(i), i + 1);
        //no
        subString(str, ans, i + 1);

    }

    public static void main(String[] args) {
        String str = "abc";
      subString(str, "", 0);
    }
}
