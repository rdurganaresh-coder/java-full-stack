package leetcode.strings.lc_1392_longest_happy_prefix.java;

// Problem: Longest Happy Prefix
// Approach 3/3: 🚀 O(n) KMP Algorithm | Beats 95% | LPS Array with Visual Trace
// Source: https://leetcode.com/problems/longest-happy-prefix/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1392 - Longest Happy Prefix (Hard)
 *
 * A string is called a happy prefix if it is a non-empty prefix which is also a suffix (excluding itself).
 *
 * Given a string s, return the longest happy prefix of s. Return an empty string "" if no such prefix exists.
 *
 * Example 1:
 *
 * Input: s = "level"
 * Output: "l"
 * Explanation: s contains 4 prefix excluding itself ("l", "le", "lev", "leve"), and suffix ("l", "el",
 * "vel", "evel"). The largest prefix which is also suffix is given by "l".
 *
 * Example 2:
 *
 * Input: s = "ababab"
 * Output: "abab"
 * Explanation: "abab" is the largest prefix which is also suffix. They can overlap in the original string.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s contains only lowercase English letters.
 */
public class Solution1392_LongestHappyPrefix_Approach3 {
    public String longestPrefix(String s) {
        char[] arr = s.toCharArray();
        int[] lps = new int[s.length()];  // LPS (Longest Prefix Suffix) array
        
        int i = 0;  // Length of previous longest prefix suffix
        int j = 1;  // Current position in string
        
        // Build LPS array using KMP algorithm
        while (j < arr.length) {
            if (arr[i] == arr[j]) {
                // Characters match: extend current prefix-suffix
                lps[j] = ++i;
                j++;
            } else {
                // Characters don't match
                if (i == 0) {
                    // No prefix to fall back to
                    lps[j++] = 0;
                } else {
                    // Fall back to previous LPS value
                    i = lps[i - 1];
                }
            }
        }
        
        // If no prefix-suffix match, return empty string
        if (lps[arr.length - 1] == 0)
            return "";
        
        // Extract the prefix-suffix from the end
        int start = arr.length - lps[arr.length - 1];
        return s.substring(start, arr.length);
    }
}
