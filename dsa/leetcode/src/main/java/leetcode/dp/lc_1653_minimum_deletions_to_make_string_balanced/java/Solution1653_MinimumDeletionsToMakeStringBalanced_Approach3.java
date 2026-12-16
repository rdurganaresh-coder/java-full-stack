package leetcode.dp.lc_1653_minimum_deletions_to_make_string_balanced.java;

// Problem: Minimum Deletions to Make String Balanced
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/minimum-deletions-to-make-string-balanced/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1653 - Minimum Deletions to Make String Balanced (Medium)
 *
 * You are given a string s consisting only of characters 'a' and 'b'.
 *
 * You can delete any number of characters in s to make s balanced. s is balanced if there is no pair of
 * indices (i,j) such that i < j and s[i] = 'b' and s[j]= 'a'.
 *
 * Return the minimum number of deletions needed to make s balanced.
 *
 * Example 1:
 *
 * Input: s = "aababbab"
 * Output: 2
 * Explanation: You can either:
 * Delete the characters at 0-indexed positions 2 and 6 ("aababbab" -> "aaabbb"), or
 * Delete the characters at 0-indexed positions 3 and 6 ("aababbab" -> "aabbbb").
 *
 * Example 2:
 *
 * Input: s = "bbaaaaabb"
 * Output: 2
 * Explanation: The only solution is to delete the first two characters.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s[i] is 'a' or 'b'.
 */
public class Solution1653_MinimumDeletionsToMakeStringBalanced_Approach3 {

    public int minimumDeletions(String s) {
        int n = s.length();
        int aCount = 0;

        // First pass: count the number of 'a's
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == 'a') aCount++;
        }

        int bCount = 0;
        int minDeletions = n;

        // Second pass: iterate through the string to compute minimum deletions
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == 'a') aCount--;
            minDeletions = Math.min(minDeletions, aCount + bCount);
            if (s.charAt(i) == 'b') bCount++;
        }

        return minDeletions;
    }
}
