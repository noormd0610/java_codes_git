 import java.util.*;

public class PickToys {

    public static int PickToys(String s, int k) {
        int left = 0;   // left pointer for sliding window
        int right = 0;  // right pointer for sliding window
        int max = 0;    // result (longest window length)
        Map<Character, Integer> map = new HashMap<>(); // store toy counts

        while (right < s.length()) {
            // step 1: add right character into the map
            char rightChar = s.charAt(right);
            map.put(rightChar, map.getOrDefault(rightChar, 0) + 1);

            // step 2: if we have more than k distinct toys, shrink window
            while (map.size() > k && left <= right) {
                char leftChar = s.charAt(left);
                map.put(leftChar, map.get(leftChar) - 1);

                if (map.get(leftChar) == 0) {
                    map.remove(leftChar); // remove toy completely if count = 0
                }
                left++; // shrink window
            }

            // step 3: if exactly k distinct toys, update max length
            if (map.size() == k) {
                max = Math.max(max, right - left + 1);
            }

            right++; // expand window
        }
        return max;
    }

    public static void main(String[] args) {
        String s = "abaccab"; // toy sequence
        int k = 2;            // only 2 distinct toys allowed
        System.out.println(PickToys(s, k)); // Output → 4 ("acca")
    }
}
