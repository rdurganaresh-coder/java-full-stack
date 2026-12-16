package leetcode.two_pointers.lc_1358_number_of_substrings_containing_all_three_characters.java;

// Problem: Number of Substrings Containing All Three Characters
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1358 - Number of Substrings Containing All Three Characters (Medium)
 *
 * Given a string s consisting only of characters a, b and c.
 *
 * Return the number of substrings containing at least one occurrence of all these characters a, b and c.
 *
 * Example 1:
 *
 * Input: s = "abcabc"
 * Output: 10
 * Explanation: The substrings containing at least one occurrence of the characters a, b and c are "abc",
 * "abca", "abcab", "abcabc", "bca", "bcab", "bcabc", "cab", "cabc" and "abc" (again).
 *
 * Example 2:
 *
 * Input: s = "aaacb"
 * Output: 3
 * Explanation: The substrings containing at least one occurrence of the characters a, b and c are "aaacb",
 * "aacb" and "acb".
 *
 * Example 3:
 *
 * Input: s = "abc"
 * Output: 1
 *
 * Constraints:
 *
 * - 3 <= s.length <= 5 x 10^4
 *
 * - s only consists of 'a', 'b' or 'c' characters.
 */
public class Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach1 {

    public int numberOfSubstrings(String s) {
        int len = s.length();
        int left = 0, right = 0;
        // Track frequency of a, b, c
        int[] freq = new int[3];
        int total = 0;

        while (right < len) {
            // Add character at right pointer to frequency array
            char curr = s.charAt(right);
            freq[curr - 'a']++;

            // While we have all required characters
            while (hasAllChars(freq)) {
                // All substrings from current window to end are valid
                // Add count of these substrings to result
                total += len - right;

                // Remove leftmost character and move left pointer
                char leftChar = s.charAt(left);
                freq[leftChar - 'a']--;
                left++;
            }

            right++;
        }

        return total;
    }

    private boolean hasAllChars(int[] freq) {
        // Check if we have at least one of each character
        return freq[0] > 0 && freq[1] > 0 && freq[2] > 0;
    }
}
