package leetcode.dp.lc_3130_find_all_possible_stable_binary_arrays_ii.java;

// Problem: Find All Possible Stable Binary Arrays II
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/find-all-possible-stable-binary-arrays-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3130 - Find All Possible Stable Binary Arrays II (Hard)
 *
 * You are given 3 positive integers num_zeros, num_ones, and limit.
 *
 * A binary array arr is called stable if:
 *
 * - The number of occurrences of 0 in arr is exactly num_zeros.
 *
 * - The number of occurrences of 1 in arr is exactly num_ones.
 *
 * - Each subarray of arr with a size greater than limit must contain at least one occurrence of both 0 and 1.
 *
 * Return an integer denoting the total number of stable binary arrays.
 *
 * Since the answer may be very large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: zero = 1, one = 1, limit = 2
 *
 * Output: 2
 *
 * Explanation:
 *
 * The two possible stable binary arrays are [1,0] and [0,1].
 *
 * Example 2:
 *
 * Input: zero = 1, one = 2, limit = 1
 *
 * Output: 1
 *
 * Explanation:
 *
 * The only possible stable binary array is [1,0,1].
 *
 * Example 3:
 *
 * Input: zero = 3, one = 3, limit = 2
 *
 * Output: 14
 *
 * Explanation:
 *
 * All the possible stable binary arrays are [0,0,1,0,1,1], [0,0,1,1,0,1], [0,1,0,0,1,1], [0,1,0,1,0,1],
 * [0,1,0,1,1,0], [0,1,1,0,0,1], [0,1,1,0,1,0], [1,0,0,1,0,1], [1,0,0,1,1,0], [1,0,1,0,0,1], [1,0,1,0,1,0],
 * [1,0,1,1,0,0], [1,1,0,0,1,0], and [1,1,0,1,0,0].
 *
 * Constraints:
 *
 * - 1 <= zero, one, limit <= 1000
 */
public class Solution3130_FindAllPossibleStableBinaryArraysIi_Approach1 {

    static final int MOD = 1000000007;
    int[][][] memo;
    int limit;

    public int numberOfStableArrays(int zero, int one, int limit) {
        this.memo = new int[zero + 1][one + 1][2];
        for (int i = 0; i <= zero; i++) {
            for (int j = 0; j <= one; j++) {
                Arrays.fill(memo[i][j], -1);
            }
        }
        this.limit = limit;
        return (dp(zero, one, 0) + dp(zero, one, 1)) % MOD;
    }

    public int dp(int zero, int one, int lastBit) {
        if (zero == 0) {
            return (lastBit == 0 || one > limit) ? 0 : 1;
        } else if (one == 0) {
            return (lastBit == 1 || zero > limit) ? 0 : 1;
        }

        if (memo[zero][one][lastBit] == -1) {
            int res = 0;
            if (lastBit == 0) {
                res = (dp(zero - 1, one, 0) + dp(zero - 1, one, 1)) % MOD;
                if (zero > limit) {
                    res = (res - dp(zero - limit - 1, one, 1) + MOD) % MOD;
                }
            } else {
                res = (dp(zero, one - 1, 0) + dp(zero, one - 1, 1)) % MOD;
                if (one > limit) {
                    res = (res - dp(zero, one - limit - 1, 0) + MOD) % MOD;
                }
            }
            memo[zero][one][lastBit] = res % MOD;
        }
        return memo[zero][one][lastBit];
    }
}
