package leetcode.stacks_queues.lc_1081_smallest_subsequence_of_distinct_characters.java;

// Problem: Smallest Subsequence of Distinct Characters
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/smallest-subsequence-of-distinct-characters/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1081 - Smallest Subsequence of Distinct Characters (Medium)
 *
 * Given a string s, return the lexicographically smallest subsequence of s that contains all the distinct
 * characters of s exactly once.
 *
 * Example 1:
 *
 * Input: s = "bcabc"
 * Output: "abc"
 *
 * Example 2:
 *
 * Input: s = "cbacdcbc"
 * Output: "acdb"
 *
 * Constraints:
 *
 * - 1 <= s.length <= 1000
 *
 * - s consists of lowercase English letters.
 *
 * Note: This question is the same as 316: https://leetcode.com/problems/remove-duplicate-letters/
 */
public class Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach1 {

    public String smallestSubsequence(String s) {
        boolean[] vis = new boolean[26];
        int[] num = new int[26];
        for (int i = 0; i < s.length(); i++) {
            num[s.charAt(i) - 'a']++;
        }

        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!vis[ch - 'a']) {
                while (sb.length() > 0 && sb.charAt(sb.length() - 1) > ch) {
                    if (num[sb.charAt(sb.length() - 1) - 'a'] > 0) {
                        vis[sb.charAt(sb.length() - 1) - 'a'] = false;
                        sb.deleteCharAt(sb.length() - 1);
                    } else {
                        break;
                    }
                }
                vis[ch - 'a'] = true;
                sb.append(ch);
            }
            num[ch - 'a'] -= 1;
        }
        return sb.toString();
    }
}
