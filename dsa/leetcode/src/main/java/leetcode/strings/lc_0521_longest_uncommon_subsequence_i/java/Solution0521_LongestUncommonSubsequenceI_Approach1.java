package leetcode.strings.lc_0521_longest_uncommon_subsequence_i.java;

// Problem: Longest Uncommon Subsequence I
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/longest-uncommon-subsequence-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #521 - Longest Uncommon Subsequence I (Easy)
 *
 * Given two strings a and b, return the length of the longest uncommon subsequence between a and b. If no
 * such uncommon subsequence exists, return -1.
 *
 * An uncommon subsequence between two strings is a string that is a subsequence of exactly one of them.
 *
 * Example 1:
 *
 * Input: a = "aba", b = "cdc"
 * Output: 3
 * Explanation: One longest uncommon subsequence is "aba" because "aba" is a subsequence of "aba" but not "cdc".
 * Note that "cdc" is also a longest uncommon subsequence.
 *
 * Example 2:
 *
 * Input: a = "aaa", b = "bbb"
 * Output: 3
 * Explanation: The longest uncommon subsequences are "aaa" and "bbb".
 *
 * Example 3:
 *
 * Input: a = "aaa", b = "aaa"
 * Output: -1
 * Explanation: Every subsequence of string a is also a subsequence of string b. Similarly, every
 * subsequence of string b is also a subsequence of string a. So the answer would be -1.
 *
 * Constraints:
 *
 * - 1 <= a.length, b.length <= 100
 *
 * - a and b consist of lower-case English letters.
 */
public class Solution0521_LongestUncommonSubsequenceI_Approach1 {
    public int findLUSlength(String a, String b) {
        if (a.equals(b)) {
            return -1;
        } else {
            return Math.max(a.length(), b.length());
        }  
    }
}
