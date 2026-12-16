package leetcode.dp.lc_2900_longest_unequal_adjacent_groups_subsequence_i.java;

// Problem: Longest Unequal Adjacent Groups Subsequence I
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/longest-unequal-adjacent-groups-subsequence-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2900 - Longest Unequal Adjacent Groups Subsequence I (Easy)
 *
 * You are given a string array words and a binary array groups both of length n.
 *
 * A subsequence of words is alternating if for any two consecutive strings in the sequence, their
 * corresponding elements at the same indices in groups are different (that is, there cannot be consecutive
 * 0 or 1).
 *
 * Your task is to select the longest alternating subsequence from words.
 *
 * Return the selected subsequence. If there are multiple answers, return any of them.
 *
 * Note: The elements in words are distinct.
 *
 * Example 1:
 *
 * Input: words = ["e","a","b"], groups = [0,0,1]
 *
 * Output: ["e","b"]
 *
 * Explanation: A subsequence that can be selected is ["e","b"] because groups[0] != groups[2]. Another
 * subsequence that can be selected is ["a","b"] because groups[1] != groups[2]. It can be demonstrated that
 * the length of the longest subsequence of indices that satisfies the condition is 2.
 *
 * Example 2:
 *
 * Input: words = ["a","b","c","d"], groups = [1,0,1,1]
 *
 * Output: ["a","b","c"]
 *
 * Explanation: A subsequence that can be selected is ["a","b","c"] because groups[0] != groups[1] and
 * groups[1] != groups[2]. Another subsequence that can be selected is ["a","b","d"] because groups[0] !=
 * groups[1] and groups[1] != groups[3]. It can be shown that the length of the longest subsequence of
 * indices that satisfies the condition is 3.
 *
 * Constraints:
 *
 * - 1 <= n == words.length == groups.length <= 100
 *
 * - 1 <= words[i].length <= 10
 *
 * - groups[i] is either 0 or 1.
 *
 * - words consists of distinct strings.
 *
 * - words[i] consists of lowercase English letters.
 */
public class Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach1 {

    public List<String> getLongestSubsequence(String[] words, int[] groups) {
        int n = words.length;
        int[] dp = new int[n];
        int[] prev = new int[n];
        int maxLen = 1, endIndex = 0;

        for (int i = 0; i < n; i++) {
            dp[i] = 1;
            prev[i] = -1;
        }
        for (int i = 1; i < n; i++) {
            int bestLen = 1;
            int bestPrev = -1;
            for (int j = i - 1; j >= 0; j--) {
                if (groups[i] != groups[j] && dp[j] + 1 > bestLen) {
                    bestLen = dp[j] + 1;
                    bestPrev = j;
                }
            }
            dp[i] = bestLen;
            prev[i] = bestPrev;
            if (dp[i] > maxLen) {
                maxLen = dp[i];
                endIndex = i;
            }
        }

        List<String> res = new ArrayList<>();
        for (int i = endIndex; i != -1; i = prev[i]) {
            res.add(words[i]);
        }
        Collections.reverse(res);
        return res;
    }
}
