package leetcode.dp.lc_0467_unique_substrings_in_wraparound_string.java;

// Problem: Unique Substrings in Wraparound String
// Approach 2/2: java code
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
public class Solution0467_UniqueSubstringsInWraparoundString_Approach2 {
    public int findSubstringInWraproundString(String s) {
   int[] dp = new int[26];
        int currLen = 0;

        for (int i = 0; i < s.length(); i++) {
            if (i > 0 && 
               (s.charAt(i) - s.charAt(i - 1) == 1 ||
                s.charAt(i - 1) == 'z' && s.charAt(i) == 'a')) {
                currLen++;
            } else {
                currLen = 1;
            }

            int idx = s.charAt(i) - 'a';
            dp[idx] = Math.max(dp[idx], currLen);
        }

        int result = 0;
        for (int val : dp) result += val;
        return result;     
    }
}
