package leetcode.dp.lc_0903_valid_permutations_for_di_sequence.java;

// Problem: Valid Permutations for DI Sequence
// Approach 3/3: Valid Permutations of DI sequence
// Source: https://leetcode.com/problems/valid-permutations-for-di-sequence/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #903 - Valid Permutations for DI Sequence (Hard)
 *
 * You are given a string s of length n where s[i] is either:
 *
 * - 'D' means decreasing, or
 *
 * - 'I' means increasing.
 *
 * A permutation perm of n + 1 integers of all the integers in the range [0, n] is called a valid
 * permutation if for all valid i:
 *
 * - If s[i] == 'D', then perm[i] > perm[i + 1], and
 *
 * - If s[i] == 'I', then perm[i] < perm[i + 1].
 *
 * Return the number of valid permutations perm. Since the answer may be large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: s = "DID"
 * Output: 5
 * Explanation: The 5 valid permutations of (0, 1, 2, 3) are:
 * (1, 0, 3, 2)
 * (2, 0, 3, 1)
 * (2, 1, 3, 0)
 * (3, 0, 2, 1)
 * (3, 1, 2, 0)
 *
 * Example 2:
 *
 * Input: s = "D"
 * Output: 1
 *
 * Constraints:
 *
 * - n == s.length
 *
 * - 1 <= n <= 200
 *
 * - s[i] is either 'I' or 'D'.
 */
public class Solution0903_ValidPermutationsForDiSequence_Approach3 {
    private static final int mod = 1_000_000_007;

    public int numPermsDISequence(String S) {
        int n = S.length();
        int[] dp = new int[n + 1]; // dp[j]: number of valid permutations ending with j
        int[] dp2 = new int[n];    // temporary array for new dp values

        Arrays.fill(dp, 1); // base case: all 1-element sequences are valid

        // Loop through each character in the string
        for (int i = 0; i < n; i++) {
            if (S.charAt(i) == 'I') {
                // Increasing case: use prefix sum
                for (int j = 0, cur = 0; j < n - i; j++) {
                    cur = (cur + dp[j]) % mod;
                    dp2[j] = cur;
                }
            } else {
                // Decreasing case: use suffix sum
                for (int j = n - i - 1, cur = 0; j >= 0; j--) {
                    cur = (cur + dp[j + 1]) % mod;
                    dp2[j] = cur;
                }
            }
            dp = Arrays.copyOf(dp2, n); // update dp with new values
        }

        return dp[0]; // total number of valid permutations
    }
}
