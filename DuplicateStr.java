
public class DuplicateStr {

    public static StringBuilder RemoveDuplicateChar(boolean arr[], StringBuilder sb, int i, String str) {
        //base case
        if (i == str.length()) {
            return sb;
        }
        //work
        if (arr[str.charAt(i) - 'a'] != true) {
            sb.append(str.charAt(i));
            arr[str.charAt(i) - 'a'] = true;
        }
        //recurive func 
        return RemoveDuplicateChar(arr, sb, i + 1, str);
    }

    public static void main(String[] args) {
        int i = 0;
        StringBuilder sb = new StringBuilder("");
        boolean arr[] = new boolean[26];
        String str = "noormahammad";
         System.out.println(RemoveDuplicateChar(arr, sb, i, str));
     
    }
}
