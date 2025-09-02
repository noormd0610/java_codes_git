
import java.util.*;

public class LongSubStr {

    public static int UniqueStrWithK(String s, int k) {
        int left = 0;
        int right = 0;
        int max = 0;
        Map<Character, Integer> map = new HashMap<>();
        while (right < s.length()) {
            //step 1 
            char rightChar = s.charAt(right);
            map.put(rightChar, (map.getOrDefault(rightChar, 0)) + 1);

            if (map.size() > k) {

                while (map.size() > k && left <= right) {

                    char leftChar = s.charAt(left);
                    map.put(leftChar, (map.get(leftChar)) - 1);

                    if ((map.get(leftChar)) == 0) {
                        map.remove(leftChar);
                    }
                    //step 3
                    left++;
                }
            }

            //step2 
            if (map.size() == k) {
                max = Math.max(max, (right - left + 1));
            }

            right++;
        }
        return max;
    }

    public static void main(String[] args) {
        String s = "aabac";
        int k = 2;
        System.out.println(UniqueStrWithK(s, k));
    }
}
//longest substring with K unique