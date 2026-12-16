package leetcode.two_pointers.lc_1163_last_substring_in_lexicographical_order.java;

// Problem: Last Substring in Lexicographical Order
// Approach 1/1: Guaranteed Understanding || Most Easy Way to know how Algo Came Up || illustration + Video
// Source: https://leetcode.com/problems/last-substring-in-lexicographical-order/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1163 - Last Substring in Lexicographical Order (Hard)
 *
 * Given a string s, return the last substring of s in lexicographical order.
 *
 * Example 1:
 *
 * Input: s = "abab"
 * Output: "bab"
 * Explanation: The substrings are ["a", "ab", "aba", "abab", "b", "ba", "bab"]. The lexicographically
 * maximum substring is "bab".
 *
 * Example 2:
 *
 * Input: s = "leetcode"
 * Output: "tcode"
 *
 * Constraints:
 *
 * - 1 <= s.length <= 4 * 10^5
 *
 * - s contains only lowercase English letters.
 */
public class Solution1163_LastSubstringInLexicographicalOrder {
    public String lastSubstring(String s) {
        int i = 0, j = 1, k = 0;
        int n = s.length();

        while (j + k < n) {
            if (s.charAt(i + k) == s.charAt(j + k)) {
                k++;
            } else if (s.charAt(i + k) > s.charAt(j + k)) {
                j = j + k + 1;
                k = 0;
            } else {
                if (i + k + 1 > j) {
                    i = j + k - 1;
                } else {
                    i = j;
                }
                j = i + 1;
                k = 0;
            }
        }

        return s.substring(i);
    }
}
