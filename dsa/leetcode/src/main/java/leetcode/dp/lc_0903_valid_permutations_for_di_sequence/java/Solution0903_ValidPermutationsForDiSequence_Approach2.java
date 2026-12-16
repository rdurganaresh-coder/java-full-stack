package leetcode.dp.lc_0903_valid_permutations_for_di_sequence.java;

// Problem: Valid Permutations for DI Sequence
// Approach 2/3: Java one-semicolon solution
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
public class Solution0903_ValidPermutationsForDiSequence_Approach2 {
    public int numPermsDISequence(String s) {
        return (int) (Arrays.stream(IntStream.range(0, s.length()).boxed().reduce(new int[]{1}, (dp, i) -> IntStream.range(0, dp.length + 1).map(j -> (int) (IntStream.range(s.charAt(i) == 'D' ? j : 0, s.charAt(i) == 'D' ? dp.length : j).mapToLong(k -> dp[k]).sum() % 1000000007)).toArray(), (a, b) -> a)).asLongStream().sum() % 1000000007);
    }
}
