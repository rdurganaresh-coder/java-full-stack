package leetcode.dp.lc_1639_number_of_ways_to_form_a_target_string_given_a_dictionary.java;

// Problem: Number of Ways to Form a Target String Given a Dictionary
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/number-of-ways-to-form-a-target-string-given-a-dictionary/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1639 - Number of Ways to Form a Target String Given a Dictionary (Hard)
 *
 * You are given a list of strings of the same length words and a string target.
 *
 * Your task is to form target using the given words under the following rules:
 *
 * - target should be formed from left to right.
 *
 * - To form the i^th character (0-indexed) of target, you can choose the k^th character of the j^th string
 * in words if target[i] = words[j][k].
 *
 * - Once you use the k^th character of the j^th string of words, you can no longer use the x^th character
 * of any string in words where x <= k. In other words, all characters to the left of or at index k become
 * unusuable for every string.
 *
 * - Repeat the process until you form the string target.
 *
 * Notice that you can use multiple characters from the same string in words provided the conditions above
 * are met.
 *
 * Return the number of ways to form target from words. Since the answer may be too large, return it modulo
 * 10^9 + 7.
 *
 * Example 1:
 *
 * Input: words = ["acca","bbbb","caca"], target = "aba"
 * Output: 6
 * Explanation: There are 6 ways to form target.
 * "aba" -> index 0 ("acca"), index 1 ("bbbb"), index 3 ("caca")
 * "aba" -> index 0 ("acca"), index 2 ("bbbb"), index 3 ("caca")
 * "aba" -> index 0 ("acca"), index 1 ("bbbb"), index 3 ("acca")
 * "aba" -> index 0 ("acca"), index 2 ("bbbb"), index 3 ("acca")
 * "aba" -> index 1 ("caca"), index 2 ("bbbb"), index 3 ("acca")
 * "aba" -> index 1 ("caca"), index 2 ("bbbb"), index 3 ("caca")
 *
 * Example 2:
 *
 * Input: words = ["abba","baab"], target = "bab"
 * Output: 4
 * Explanation: There are 4 ways to form target.
 * "bab" -> index 0 ("baab"), index 1 ("baab"), index 2 ("abba")
 * "bab" -> index 0 ("baab"), index 1 ("baab"), index 3 ("baab")
 * "bab" -> index 0 ("baab"), index 2 ("baab"), index 3 ("baab")
 * "bab" -> index 1 ("abba"), index 2 ("baab"), index 3 ("baab")
 *
 * Constraints:
 *
 * - 1 <= words.length <= 1000
 *
 * - 1 <= words[i].length <= 1000
 *
 * - All strings in words have the same length.
 *
 * - 1 <= target.length <= 1000
 *
 * - words[i] and target contain only lowercase English letters.
 */
public class Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach2 {

    public int numWays(String[] words, String target) {
        int wordLength = words[0].length();
        int targetLength = target.length();
        final int MOD = 1000000007;

        // Step 1: Calculate frequency of each character at every index in
        // "words".
        int[][] charFrequency = new int[wordLength][26];
        for (String word : words) {
            for (int j = 0; j < wordLength; ++j) {
                charFrequency[j][word.charAt(j) - 'a']++;
            }
        }

        // Step 2: Initialize a DP table.
        long[][] dp = new long[wordLength + 1][targetLength + 1];

        // Base case: There is one way to form an empty target string.
        for (int currWord = 0; currWord <= wordLength; ++currWord) {
            dp[currWord][0] = 1;
        }

        // Step 3: Fill the DP table.
        for (int currWord = 1; currWord <= wordLength; ++currWord) {
            for (int currTarget = 1; currTarget <= targetLength; ++currTarget) {
                // Carry over the previous value (not using this index of
                // "words").
                dp[currWord][currTarget] = dp[currWord - 1][currTarget];

                // Add ways using the current index of "words" if the characters
                // match.
                int curPos = target.charAt(currTarget - 1) - 'a';
                dp[currWord][currTarget] +=
                    (charFrequency[currWord - 1][curPos] *
                        dp[currWord - 1][currTarget - 1]) %
                    MOD;
                dp[currWord][currTarget] %= MOD;
            }
        }

        // Step 4: The result is in dp[wordLength][targetLength].
        return (int) dp[wordLength][targetLength];
    }
}
