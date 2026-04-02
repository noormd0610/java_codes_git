 import java.util.*;

public class CountOccorAnagrams {

    public static int Ananagrams(String str, String p) {
        // Step 1: Build frequency map of pattern
        Map<Character, Integer> map = new HashMap<>();
        char pCh[] = p.toCharArray();
        for (char ch : pCh) {
            map.put(ch, (map.getOrDefault(ch, 0)) + 1);
        }

        int k = p.length();        // size of the window
        int count = map.size();    // number of distinct chars still unmatched
        int result = 0;            // number of anagrams found
        int left = 0;              // window start pointer
        int right = 0;             // window end pointer

        // Step 2: Slide the window
        while (right < str.length()) {

            // Process current right character
            char rightChar = str.charAt(right);
            if (map.containsKey(rightChar)) {
                // reduce frequency since we've used this char
                map.put(rightChar, map.get(rightChar) - 1);

                // if freq becomes zero -> we matched this char fully
                if (map.get(rightChar) == 0) {
                    count--;
                }
            }

            // Step 3: When window size == k
            if ((right - left + 1) == k) {

                // If all characters matched -> valid anagram
                if (count == 0) {
                    result++;
                }

                // Before sliding window forward, remove the left char
                char leftChar = str.charAt(left);
                if (map.containsKey(leftChar)) {
                    // put frequency back since we are discarding this char
                    map.put(leftChar, map.get(leftChar) + 1);

                    // if freq becomes 1 -> means this char is now unmatched
                    if (map.get(leftChar) == 1) {
                        count++;
                    }
                }

                // shrink window from left
                left++;
            }

            // expand window
            right++;
        }
        return result;
    }

    public static void main(String[] args) {
        String str = "aabaabaa";
        String p = "aaba";
        System.out.println(Ananagrams(str, p)); // Output: 4
    }
}


//🔑 Key points this problem teaches:

//Sliding window template → expand right, check condition, shrink left.

//HashMap for frequency counting → common trick in substring problems.

//Count variable → tracks how many distinct chars are still unmatched, avoids comparing whole maps.

//Efficiency → avoids recomputing frequency map for every substring like brute force.
