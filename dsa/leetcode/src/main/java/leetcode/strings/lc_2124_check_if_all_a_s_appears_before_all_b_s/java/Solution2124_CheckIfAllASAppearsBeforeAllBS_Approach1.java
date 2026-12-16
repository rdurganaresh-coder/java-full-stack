package leetcode.strings.lc_2124_check_if_all_a_s_appears_before_all_b_s.java;

// Problem: Check if All A's Appears Before All B's
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/check-if-all-as-appears-before-all-bs/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2124 - Check if All A's Appears Before All B's (Easy)
 *
 * Given a string s consisting of only the characters 'a' and 'b', return true if every 'a' appears before
 * every 'b' in the string. Otherwise, return false.
 *
 * Example 1:
 *
 * Input: s = "aaabbb"
 * Output: true
 * Explanation:
 * The 'a's are at indices 0, 1, and 2, while the 'b's are at indices 3, 4, and 5.
 * Hence, every 'a' appears before every 'b' and we return true.
 *
 * Example 2:
 *
 * Input: s = "abab"
 * Output: false
 * Explanation:
 * There is an 'a' at index 2 and a 'b' at index 1.
 * Hence, not every 'a' appears before every 'b' and we return false.
 *
 * Example 3:
 *
 * Input: s = "bbb"
 * Output: true
 * Explanation:
 * There are no 'a's, hence, every 'a' appears before every 'b' and we return true.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 100
 *
 * - s[i] is either 'a' or 'b'.
 */
public class Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach1 {

    public boolean checkString(String s) {
        int n = s.length();
        int lasta = -1; // Index of the last occurrence of 'a'
        int firstb = n; // Index of the first occurrence of 'b'
        for (int i = 0; i < n; ++i) {
            if (s.charAt(i) == 'a') {
                lasta = Math.max(lasta, i);
            } else {
                firstb = Math.min(firstb, i);
            }
        }
        return lasta < firstb;
    }
}
