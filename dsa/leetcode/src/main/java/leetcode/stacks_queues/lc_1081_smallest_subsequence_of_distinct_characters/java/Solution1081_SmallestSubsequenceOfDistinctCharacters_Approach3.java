package leetcode.stacks_queues.lc_1081_smallest_subsequence_of_distinct_characters.java;

// Problem: Smallest Subsequence of Distinct Characters
// Approach 3/3: greedy + monotonic stack | video solution available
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
public class Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach3 {
    public String smallestSubsequence(String s) {
        int[] last = new int[26];

        for (int i = 0; i < s.length(); i++)
            last[s.charAt(i) - 'a'] = i;

        boolean[] inStack = new boolean[26];
        StringBuilder st = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (inStack[ch - 'a'])
                continue;

            while (st.length() > 0 && st.charAt(st.length() - 1) > ch && last[st.charAt(st.length() - 1) - 'a'] > i) {
                inStack[st.charAt(st.length() - 1) - 'a'] = false;
                st.deleteCharAt(st.length() - 1);
            }

            st.append(ch);
            inStack[ch - 'a'] = true;
        }

        return st.toString();
    }
}
