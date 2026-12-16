package leetcode.two_pointers.lc_2516_take_k_of_each_character_from_left_and_right.java;

// Problem: Take K of Each Character From Left and Right
// Approach 3/3: ✅Sliding Window Maximum  O(N), [C++ , Java, Python3]
// Source: https://leetcode.com/problems/take-k-of-each-character-from-left-and-right/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2516 - Take K of Each Character From Left and Right (Medium)
 *
 * You are given a string s consisting of the characters 'a', 'b', and 'c' and a non-negative integer k.
 * Each minute, you may take either the leftmost character of s, or the rightmost character of s.
 *
 * Return the minimum number of minutes needed for you to take at least k of each character, or return -1 if
 * it is not possible to take k of each character.
 *
 * Example 1:
 *
 * Input: s = "aabaaaacaabc", k = 2
 * Output: 8
 * Explanation:
 * Take three characters from the left of s. You now have two 'a' characters, and one 'b' character.
 * Take five characters from the right of s. You now have four 'a' characters, two 'b' characters, and two
 * 'c' characters.
 * A total of 3 + 5 = 8 minutes is needed.
 * It can be proven that 8 is the minimum number of minutes needed.
 *
 * Example 2:
 *
 * Input: s = "a", k = 1
 * Output: -1
 * Explanation: It is not possible to take one 'b' or 'c' so return -1.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists of only the letters 'a', 'b', and 'c'.
 *
 * - 0 <= k <= s.length
 */
public class Solution2516_TakeKOfEachCharacterFromLeftAndRight_Approach3 {
    public int takeCharacters(String s, int k) {

        // If no characters are required
        if (k == 0) {
            return 0;
        }

        int n = s.length();

        // Frequency of a, b, c
        int[] freq = new int[3];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Not enough characters available
        if (freq[0] < k || freq[1] < k || freq[2] < k) {
            return -1;
        }

        int left = 0;
        int maxWindowSize = 0;

        /*
            Find the largest middle window we can keep
            such that outside the window there are still
            at least k of each character.
        */

        for (int right = 0; right < n; right++) {

            freq[s.charAt(right) - 'a']--;

            while (freq[s.charAt(right) - 'a'] < k) {
                freq[s.charAt(left) - 'a']++;
                left++;
            }

            maxWindowSize = Math.max(maxWindowSize, right - left + 1);
        }

        return n - maxWindowSize;
    }
}
