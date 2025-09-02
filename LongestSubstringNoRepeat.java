 import java.util.*;

public class LongestSubstringNoRepeat{

    // Function to find length of longest substring without repeating characters
    public static int LongSubstringNoRepeat(String s ) {
        int left = 0;              // Left boundary of sliding window
        int right = 0;             // Right boundary of sliding window
        int max = 0;               // To store maximum length found
        Map<Character, Integer> map = new HashMap<>();  // Map to store frequency of chars in window

        while (right < s.length()) {

            // Step 1: Add current character to the map or increase its count
            char rightChar = s.charAt(right);
            map.put(rightChar,(map.getOrDefault(rightChar, 0)) + 1);

            // Step 2: If window length > number of unique chars → duplicate exists
            if (map.size() < (right - left + 1)) {

                // Shrink window from left until all characters are unique
                while (map.size() < (right - left + 1) && left <= right) {
                    char leftChar = s.charAt(left);
                    map.put(leftChar, (map.get(leftChar)) - 1);

                    // Remove character from map if its count becomes 0
                    if ((map.get(leftChar)) == 0) {
                        map.remove(leftChar);
                    }
                    left++; // Move left pointer forward
                }
            }

            // Step 3: If all characters in window are unique → update max
            if (map.size() == (right - left + 1)) {
                max = Math.max(max, (right - left + 1));
            }

            // Step 4: Expand window by moving right pointer
            right++;
        }
        return max;  // Return the length of longest unique substring
    }

    public static void main(String[] args) {
        String s = "abcabcbb";
        System.out.println(LongSubstringNoRepeat(s));  // Output: 2
    }
}
