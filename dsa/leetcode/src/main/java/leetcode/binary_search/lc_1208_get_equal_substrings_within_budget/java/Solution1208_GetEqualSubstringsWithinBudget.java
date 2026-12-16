package leetcode.binary_search.lc_1208_get_equal_substrings_within_budget.java;

// Problem: Get Equal Substrings Within Budget
// Approach 1/1: Official Editorial #1
// Source: https://leetcode.com/problems/get-equal-substrings-within-budget/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1208 - Get Equal Substrings Within Budget (Medium)
 *
 * You are given two strings s and t of the same length and an integer maxCost.
 *
 * You want to change s to t. Changing the i^th character of s to i^th character of t costs |s[i] - t[i]|
 * (i.e., the absolute difference between the ASCII values of the characters).
 *
 * Return the maximum length of a substring of s that can be changed to be the same as the corresponding
 * substring of t with a cost less than or equal to maxCost. If there is no substring from s that can be
 * changed to its corresponding substring from t, return 0.
 *
 * Example 1:
 *
 * Input: s = "abcd", t = "bcdf", maxCost = 3
 * Output: 3
 * Explanation: "abc" of s can change to "bcd".
 * That costs 3, so the maximum length is 3.
 *
 * Example 2:
 *
 * Input: s = "abcd", t = "cdef", maxCost = 3
 * Output: 1
 * Explanation: Each character in s costs 2 to change to character in t,  so the maximum length is 1.
 *
 * Example 3:
 *
 * Input: s = "abcd", t = "acde", maxCost = 0
 * Output: 1
 * Explanation: You cannot make any change, so the maximum length is 1.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - t.length == s.length
 *
 * - 0 <= maxCost <= 10^6
 *
 * - s and t consist of only lowercase English letters.
 */
public class Solution1208_GetEqualSubstringsWithinBudget {

    public int equalSubstring(String s, String t, int maxCost) {
        int N = s.length();

        int maxLen = 0;
        // Starting index of the current substring
        int start = 0;
        // Cost of converting the current substring in s to t
        int currCost = 0;

        for (int i = 0; i < N; i++) {
            // Add the current index to the substring
            currCost += Math.abs(s.charAt(i) - t.charAt(i));

            // Remove the indices from the left end till the cost becomes less than or equal to maxCost
            while (currCost > maxCost) {
                currCost -= Math.abs(s.charAt(start) - t.charAt(start));
                start++;
            }

            maxLen = Math.max(maxLen, i - start + 1);
        }

        return maxLen;
    }
}
