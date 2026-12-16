package leetcode.two_pointers.lc_1234_replace_the_substring_for_balanced_string.java;

// Problem: Replace the Substring for Balanced String
// Approach 1/1: replace-the-substring-for-balanced-string || JAVA SOLUTION
// Source: https://leetcode.com/problems/replace-the-substring-for-balanced-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1234 - Replace the Substring for Balanced String (Medium)
 *
 * You are given a string s of length n containing only four kinds of characters: 'Q', 'W', 'E', and 'R'.
 *
 * A string is said to be balanced if each of its characters appears n / 4 times where n is the length of
 * the string.
 *
 * Return the minimum length of the substring that can be replaced with any other string of the same length
 * to make s balanced. If s is already balanced, return 0.
 *
 * Example 1:
 *
 * Input: s = "QWER"
 * Output: 0
 * Explanation: s is already balanced.
 *
 * Example 2:
 *
 * Input: s = "QQWE"
 * Output: 1
 * Explanation: We need to replace a 'Q' to 'R', so that "RQWE" (or "QRWE") is balanced.
 *
 * Example 3:
 *
 * Input: s = "QQQW"
 * Output: 2
 * Explanation: We can replace the first "QQ" to "ER".
 *
 * Constraints:
 *
 * - n == s.length
 *
 * - 4 <= n <= 10^5
 *
 * - n is a multiple of 4.
 *
 * - s contains only 'Q', 'W', 'E', and 'R'.
 */
public class Solution1234_ReplaceTheSubstringForBalancedString {
    public int balancedString(String s) {
        Map<Character, Integer> freq = new HashMap<>();
        freq.put('Q', 0);
        freq.put('W', 0);
        freq.put('E', 0);
        freq.put('R', 0);

        for (char c : s.toCharArray()) {
            freq.put(c, freq.get(c) + 1);
        }

        int target = s.length() / 4;
        int left = 0, minLen = s.length();

        
        for (int right = 0; right < s.length(); right++) {
            char rightChar = s.charAt(right);
            freq.put(rightChar, freq.get(rightChar) - 1);

            
            while (left < s.length() &&
                   freq.get('Q') <= target &&
                   freq.get('W') <= target &&
                   freq.get('E') <= target &&
                   freq.get('R') <= target) {

                minLen = Math.min(minLen, right - left + 1);

               
                char leftChar = s.charAt(left);
                freq.put(leftChar, freq.get(leftChar) + 1);
                left++;
            }
        }

        return minLen;
    }
}
