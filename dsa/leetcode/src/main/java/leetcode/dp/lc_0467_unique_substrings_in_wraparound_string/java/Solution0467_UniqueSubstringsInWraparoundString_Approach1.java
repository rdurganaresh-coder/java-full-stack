package leetcode.dp.lc_0467_unique_substrings_in_wraparound_string.java;

// Problem: Unique Substrings in Wraparound String
// Approach 1/2: Wraparound Substring Contribution Tracker | Beats 100% ✅
// Source: https://leetcode.com/problems/unique-substrings-in-wraparound-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #467 - Unique Substrings in Wraparound String (Medium)
 *
 * We define the string base to be the infinite wraparound string of "abcdefghijklmnopqrstuvwxyz", so base
 * will look like this:
 *
 * - "...zabcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyzabcd....".
 *
 * Given a string s, return the number of unique non-empty substrings of s are present in base.
 *
 * Example 1:
 *
 * Input: s = "a"
 * Output: 1
 * Explanation: Only the substring "a" of s is in base.
 *
 * Example 2:
 *
 * Input: s = "cac"
 * Output: 2
 * Explanation: There are two substrings ("a", "c") of s in base.
 *
 * Example 3:
 *
 * Input: s = "zab"
 * Output: 6
 * Explanation: There are six substrings ("z", "a", "b", "za", "ab", and "zab") of s in base.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists of lowercase English letters.
 */
public class Solution0467_UniqueSubstringsInWraparoundString_Approach1 {
    public int findSubstringInWraproundString(String p) {
        int[] count = new int[26];
        int len = 0, sum = 0, prev = -2;

        // Track the longest wraparound substring ending at each letter.
        for (int i = 0, n = p.length(); i < n; i++) {
            int c = p.charAt(i) - 'a';

            // Extend only for consecutive letters, including z -> a.
            len = (c == prev + 1 || prev == 25 && c == 0) ? len + 1 : 1;

            // Add only the increase in the maximum for this letter.
            if (len > count[c]) {
                sum += len - count[c];
                count[c] = len;
            }
            prev = c;
        }
        return sum;
    }
}
