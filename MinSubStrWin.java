 import java.util.*;

public class MinSubStrWin {

    public static int MinSubStrWin(String s, String t) {
        // If target string is longer than source → impossible
        if(s.length() < t.length()) return 0;

        int left = 0;
        int right = 0;

        // Step 0: Store frequency of characters in t
        Map<Character, Integer> map = new HashMap<>();
        char tArr[] = t.toCharArray();
        for (char ch : tArr) {
            map.put(ch, (map.getOrDefault(ch, 0)) + 1);
        }

        // count → number of unique characters still required
        int count = map.size();

        // track minimum length
        int min = Integer.MAX_VALUE;

        // Sliding window with two pointers
        while (right < s.length()) {

            // Step 1: Expand window by including s[right]
            char rightChar = s.charAt(right);
            if (map.containsKey(rightChar)) {
                map.put(rightChar, (map.get(rightChar)) - 1);

                // if requirement of this char is met
                if (map.get(rightChar) == 0) {
                    count--; // one unique char fulfilled
                }
            }

            // Step 2: When all required chars are satisfied
            while (count == 0) {
                // update minimum window size
                min = Math.min(min, (right - left + 1));

                // Step 3: Try to shrink window from left side
                char leftChar = s.charAt(left);
                if (map.containsKey(leftChar)) {
                    map.put(leftChar, (map.get(leftChar)) + 1);

                    // if removing makes char needed again → increase count
                    if (map.get(leftChar) >= 1) {
                        count++;
                    }
                }
                left++; // move left pointer
            }

            // expand window
            right++;
        }

        // if no valid window found, return 0
        return min == Integer.MAX_VALUE ? 0 : min;
    }

    public static void main(String[] args) {
        String s = "totmt";
        String t = "t";
        System.out.println(MinSubStrWin(s, t));  
    }
}
