package leetcode.dp.lc_3389_minimum_operations_to_make_character_frequencies_equal.java;

// Problem: Minimum Operations to Make Character Frequencies Equal
// Approach 3/3: Short solution with commented code- TC: O(n) SC: O(1)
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
public class Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach3 {
    public int makeStringGood(String s) {
        char[] str = s.toCharArray();
        int n = str.length;
        int[] cnt = new int[26];
        for (char c : str) {
            cnt[c - 'a']++;
        }
        int minFreq = n + 1;
        int maxFreq = 0;
        for (int charFreq : cnt) {
            if (charFreq > 0) {
                minFreq = Math.min(minFreq, charFreq);
                maxFreq = Math.max(maxFreq, charFreq);
            }
        }
        if (minFreq == maxFreq) return 0;
        int[][] dp = new int[26][2];
        int ans = n;
        for (int targetFreq = minFreq; targetFreq <= maxFreq; targetFreq++) {
            dp[0][0] = cnt[0];
            dp[0][1] = Math.abs(cnt[0] - targetFreq);
            for (int j = 1; j < 26; j++) {
                dp[j][0] = Math.min(dp[j - 1][0], dp[j - 1][1]) + cnt[j];
                int costForCurrentCharJ;
                if (cnt[j] >= targetFreq) {
                    costForCurrentCharJ = cnt[j] - targetFreq;
                    dp[j][1] = Math.min(dp[j - 1][0], dp[j - 1][1]) + costForCurrentCharJ;
                } else {
                    int costFromPrevState0 = targetFreq - Math.min(targetFreq, cnt[j] + cnt[j-1]);
                    int availableFromPrevState1 = Math.max(0, cnt[j-1] - targetFreq);
                    int costFromPrevState1 = targetFreq - Math.min(targetFreq, cnt[j] + availableFromPrevState1);
                    dp[j][1] = Math.min(dp[j - 1][0] + costFromPrevState0,dp[j - 1][1] + costFromPrevState1);
                }
            }
            ans = Math.min(ans, Math.min(dp[25][0], dp[25][1]));
        }
        return ans;
    }
}
