package leetcode.trees.lc_0139_word_break.java;

// Problem: Word Break
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/word-break/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #139 - Word Break (Medium)
 *
 * Given a string s and a dictionary of strings wordDict, return true if s can be segmented into a space-
 * separated sequence of one or more dictionary words.
 *
 * Note that the same word in the dictionary may be reused multiple times in the segmentation.
 *
 * Example 1:
 *
 * Input: s = "leetcode", wordDict = ["leet","code"]
 * Output: true
 * Explanation: Return true because "leetcode" can be segmented as "leet code".
 *
 * Example 2:
 *
 * Input: s = "applepenapple", wordDict = ["apple","pen"]
 * Output: true
 * Explanation: Return true because "applepenapple" can be segmented as "apple pen apple".
 * Note that you are allowed to reuse a dictionary word.
 *
 * Example 3:
 *
 * Input: s = "catsandog", wordDict = ["cats","dog","sand","and","cat"]
 * Output: false
 *
 * Constraints:
 *
 * - 1 <= s.length <= 300
 *
 * - 1 <= wordDict.length <= 1000
 *
 * - 1 <= wordDict[i].length <= 20
 *
 * - s and wordDict[i] consist of only lowercase English letters.
 *
 * - All the strings of wordDict are unique.
 */
public class Solution0139_WordBreak_Approach3 {
    public boolean wordBreak(String s, List<String> wordDict) {
        boolean[] dp = new boolean[s.length()];
        for (int i = 0; i < s.length(); i++) {
            for (String word : wordDict) {
                // Handle out of bounds case
                if (i < word.length() - 1) {
                    continue;
                }

                if (i == word.length() - 1 || dp[i - word.length()]) {
                    if (
                        s.substring(i - word.length() + 1, i + 1).equals(word)
                    ) {
                        dp[i] = true;
                        break;
                    }
                }
            }
        }

        return dp[s.length() - 1];
    }
}
