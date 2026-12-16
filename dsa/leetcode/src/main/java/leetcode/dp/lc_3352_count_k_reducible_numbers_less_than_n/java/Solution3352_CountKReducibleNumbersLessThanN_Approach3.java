package leetcode.dp.lc_3352_count_k_reducible_numbers_less_than_n.java;

// Problem: Count K-Reducible Numbers Less Than N
// Approach 3/3: Java Detailed and Clear Solution PS: It took me 2 days to understand
// Source: https://leetcode.com/problems/count-k-reducible-numbers-less-than-n/

import java.util.*;

import java.util.Arrays;

/**
 * [PROBLEM STATEMENT]
 * #3352 - Count K-Reducible Numbers Less Than N (Hard)
 *
 * You are given a binary string s representing a number n in its binary form.
 *
 * You are also given an integer k.
 *
 * An integer x is called k-reducible if performing the following operation at most k times reduces it to 1:
 *
 * - Replace x with the count of set bits in its binary representation.
 *
 * For example, the binary representation of 6 is "110". Applying the operation once reduces it to 2 (since
 * "110" has two set bits). Applying the operation again to 2 (binary "10") reduces it to 1 (since "10" has
 * one set bit).
 *
 * Return an integer denoting the number of positive integers less than n that are k-reducible.
 *
 * Since the answer may be too large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: s = "111", k = 1
 *
 * Output: 3
 *
 * Explanation:
 *
 * n = 7. The 1-reducible integers less than 7 are 1, 2, and 4.
 *
 * Example 2:
 *
 * Input: s = "1000", k = 2
 *
 * Output: 6
 *
 * Explanation:
 *
 * n = 8. The 2-reducible integers less than 8 are 1, 2, 3, 4, 5, and 6.
 *
 * Example 3:
 *
 * Input: s = "1", k = 3
 *
 * Output: 0
 *
 * Explanation:
 *
 * There are no positive integers less than n = 1, so the answer is 0.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 800
 *
 * - s has no leading zeros.
 *
 * - s consists only of the characters '0' and '1'.
 *
 * - 1 <= k <= 5
 */
public class Solution3352_CountKReducibleNumbersLessThanN_Approach3 {
    static final int MOD = 1_000_000_007;

    public int countKReducibleNumbers(String s, int k) {
        int length = s.length();
        char[] binary = s.toCharArray();

        // Precompute the reduction steps required for each number
        int[] reductionSteps = new int[length + 1];
        Arrays.fill(reductionSteps, -1);
        reductionSteps[1] = 0;
        for (int i = 2; i <= length; i++) {
            reductionSteps[i] = 1 + reductionSteps[Integer.bitCount(i)];
        }

        // Compute binomial coefficients
        int[][] binomial = new int[length + 1][length + 1]; // Adjust size
        binomial[0][0] = 1;
        for (int i = 1; i <= length; i++) { // Adjust loop bounds
            binomial[i][0] = 1;
            for (int j = 1; j <= i; j++) {
                binomial[i][j] = (binomial[i - 1][j] + binomial[i - 1][j - 1]) % MOD;
            }
        }

        int count = 0;
        int onesSoFar = 0;

        for (int i = 0; i < length; i++) {
            if (binary[i] == '0') continue;
            int remainingBits = length - i - 1;

            for (int j = 0; j <= remainingBits; j++) {
                if (reductionSteps[onesSoFar + j] >= k) continue; // Fix condition
                count = (count + binomial[remainingBits][j]) % MOD;
            }
            onesSoFar++;
        }

        return count-1;
    }
}
