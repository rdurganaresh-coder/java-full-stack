package leetcode.dp.lc_3389_minimum_operations_to_make_character_frequencies_equal.java;

// Problem: Minimum Operations to Make Character Frequencies Equal
// Approach 1/3: 100% Beats | (C, C++, Python, Java, JS, Go, Swift, PHP) | Easy Sorting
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
public class Solution3389_MinimumOperationsToMakeCharacterFrequenciesEqual_Approach1 {
    public int makeStringGood(String s) {
        int[] cnt = new int[26];
        int n = s.length();
        int mx = 0;
        for (int i = 0; i < n; i++) {
            int idx = s.charAt(i) - 'a';
            cnt[idx]++;
            if (cnt[idx] > mx) mx = cnt[idx];
        }

        int result = n;
        final int INF = 1_000_000_000;

        for (int f = 1; f <= mx; f++) {
            int dp0 = 0, dp1 = INF, dp2 = INF;

            for (int i = 0; i < 26; i++) {
                int prevMin = Math.min(dp0, Math.min(dp1, dp2));
                int nextDp0 = INF, nextDp1 = INF, nextDp2 = INF;

                if (cnt[i] == 0) {
                    nextDp0 = prevMin;
                } else if (cnt[i] >= f) {
                    int excess = cnt[i] - f;
                    nextDp0 = prevMin + excess;
                    nextDp1 = prevMin + excess;
                    nextDp2 = prevMin + cnt[i];
                } else {
                    int need = f - cnt[i];
                    int c1 = (i > 0 && cnt[i - 1] >= f) ? (cnt[i - 1] - f) : 0;
                    int c2 = (i > 0) ? cnt[i - 1] : 0;

                    int op0 = dp0 + need;
                    int op1 = (dp1 < INF) ? dp1 + Math.max(0, need - c1) : INF;
                    int op2 = (dp2 < INF) ? dp2 + Math.max(0, need - c2) : INF;

                    nextDp0 = Math.min(op0, Math.min(op1, op2));
                    nextDp2 = prevMin + cnt[i];
                }

                dp0 = nextDp0;
                dp1 = nextDp1;
                dp2 = nextDp2;
            }

            result = Math.min(result, Math.min(dp0, Math.min(dp1, dp2)));
        }

        return result;
    }
}
