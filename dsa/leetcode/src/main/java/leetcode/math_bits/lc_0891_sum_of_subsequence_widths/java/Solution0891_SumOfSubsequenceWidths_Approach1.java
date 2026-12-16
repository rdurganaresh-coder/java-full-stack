package leetcode.math_bits.lc_0891_sum_of_subsequence_widths.java;

// Problem: Sum of Subsequence Widths
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/sum-of-subsequence-widths/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #891 - Sum of Subsequence Widths (Hard)
 *
 * The width of a sequence is the difference between the maximum and minimum elements in the sequence.
 *
 * Given an array of integers nums, return the sum of the widths of all the non-empty subsequences of nums.
 * Since the answer may be very large, return it modulo 10^9 + 7.
 *
 * A subsequence is a sequence that can be derived from an array by deleting some or no elements without
 * changing the order of the remaining elements. For example, [3,6,2,7] is a subsequence of the array
 * [0,3,1,6,2,2,7].
 *
 * Example 1:
 *
 * Input: nums = [2,1,3]
 * Output: 6
 * Explanation: The subsequences are [1], [2], [3], [2,1], [2,3], [1,3], [2,1,3].
 * The corresponding widths are 0, 0, 0, 1, 1, 2, 2.
 * The sum of these widths is 6.
 *
 * Example 2:
 *
 * Input: nums = [2]
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^5
 */
public class Solution0891_SumOfSubsequenceWidths_Approach1 {
    public int sumSubseqWidths(int[] A) {
        int MOD = 1_000_000_007;
        int N = A.length;
        Arrays.sort(A);

        long[] pow2 = new long[N];
        pow2[0] = 1;
        for (int i = 1; i < N; ++i)
            pow2[i] = pow2[i-1] * 2 % MOD;

        long ans = 0;
        for (int i = 0; i < N; ++i)
            ans = (ans + (pow2[i] - pow2[N-1-i]) * A[i]) % MOD;

        return (int) ans;
    }
}
