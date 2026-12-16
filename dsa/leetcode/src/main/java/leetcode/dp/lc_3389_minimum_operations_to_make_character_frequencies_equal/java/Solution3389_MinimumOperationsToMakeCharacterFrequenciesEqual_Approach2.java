package leetcode.dp.lc_3389_minimum_operations_to_make_character_frequencies_equal.java;

// Problem: Minimum Operations to Make Character Frequencies Equal
// Approach 2/3: Java Solution
// Source: https://leetcode.com/problems/minimum-operations-to-make-character-frequencies-equal/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3389 - Minimum Operations to Make Character Frequencies Equal (Hard)
 *
 * You are given a string s.
 *
 * A string t is called good if all characters of t occur the same number of times.
 *
 * You can perform the following operations any number of times:
 *
 * - Delete a character from s.
 *
 * - Insert a character in s.
 *
 * - Change a character in s to its next letter in the alphabet.
 *
 * Note that you cannot change 'z' to 'a' using the third operation.
 *
 * Return the minimum number of operations required to make s good.
 *
 * Example 1:
 *
 * Input: s = "acab"
 *
 * Output: 1
 *
 * Explanation:
 *
 * We can make s good by deleting one occurrence of character 'a'.
 *
 * Example 2:
 *
 * Input: s = "wddw"
 *
 * Output: 0
 *
 * Explanation:
 *
 * We do not need to perform any operations since s is initially good.
 *
 * Example 3:
 *
 * Input: s = "aaabc"
 *
 * Output: 2
 *
 * Explanation:
 *
 * We can make s good by applying these operations:
 *
 * - Change one occurrence of 'a' to 'b'
 *
 * - Insert one occurrence of 'c' into s
 *
 * Constraints:
 *
 * - 3 <= s.length <= 2 * 10^4
 *
 * - s contains only lowercase English letters.
 */
public class Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach2 {
    public int makeStringGood(String s) {
        int[] cnt = new int[26];
        for (char ch : s.toCharArray()) cnt[ch - 'a']++;

        int maxCnt = 0;
        for (int c : cnt) maxCnt = Math.max(maxCnt, c);

        int best = s.length(); // delete everything as a fallback
        long[] dp = new long[27];

        for (int t = 1; t <= maxCnt; t++) {
            dp[0] = 0;
            for (int i = 0; i < 26; i++) {
                int c = cnt[i];

                // Fix letter i on its own
                long single;
                if (c == 0) single = 0;
                else if (c >= t) single = c - t;
                else single = Math.min(c, t - c);
                dp[i + 1] = dp[i] + single;

                // Pair with previous letter: move its extras into letter i
                if (i > 0 && c < t) {
                    int cj = cnt[i - 1];
                    int d = t - c;
                    long pair = Math.max(cj, d); // empty letter i-1
                    if (cj >= t) pair = Math.min(pair, Math.max(cj - t, d)); // keep t of letter i-1
                    dp[i + 1] = Math.min(dp[i + 1], dp[i - 1] + pair);
                }
            }
            best = (int) Math.min(best, dp[26]);
        }
        return best;
    }
}
