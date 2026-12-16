package leetcode.dp.lc_1866_number_of_ways_to_rearrange_sticks_with_k_sticks_visible.java;

// Problem: Number of Ways to Rearrange Sticks With K Sticks Visible
// Approach 2/2: epic dp solution
// Source: https://leetcode.com/problems/number-of-ways-to-rearrange-sticks-with-k-sticks-visible/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1866 - Number of Ways to Rearrange Sticks With K Sticks Visible (Hard)
 *
 * There are n uniquely-sized sticks whose lengths are integers from 1 to n. You want to arrange the sticks
 * such that exactly k sticks are visible from the left. A stick is visible from the left if there are no
 * longer sticks to the left of it.
 *
 * - For example, if the sticks are arranged [1,3,2,5,4], then the sticks with lengths 1, 3, and 5 are
 * visible from the left.
 *
 * Given n and k, return the number of such arrangements. Since the answer may be large, return it modulo
 * 10^9 + 7.
 *
 * Example 1:
 *
 * Input: n = 3, k = 2
 * Output: 3
 * Explanation: [1,3,2], [2,3,1], and [2,1,3] are the only arrangements such that exactly 2 sticks are visible.
 * The visible sticks are underlined.
 *
 * Example 2:
 *
 * Input: n = 5, k = 5
 * Output: 1
 * Explanation: [1,2,3,4,5] is the only arrangement such that all 5 sticks are visible.
 * The visible sticks are underlined.
 *
 * Example 3:
 *
 * Input: n = 20, k = 11
 * Output: 647427950
 * Explanation: There are 647427950 (mod 10^9 + 7) ways to rearrange the sticks such that exactly 11 sticks
 * are visible.
 *
 * Constraints:
 *
 * - 1 <= n <= 1000
 *
 * - 1 <= k <= n
 */
public class Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach2 {
    public int rearrangeSticks(int n, int k) {
        int MOD = 1_000_000_007;
        long[][] dp = new long[n + 1][k + 1];
        dp[0][0] = 1;
        //dp[n][0] = 0;
        //dp[0][k] = 0;
        //dp[n][k] = 0 when k > n
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= Math.min(i, k); j++) {
                //smallest stick is first - at the remaining n-1 places we need to place k-1 sticks +
                //smallest stick is somewhere else, its place can be chosen at n-1 ways, k sticks must still be visible
                dp[i][j] = (dp[i-1][j-1] + (long) (i - 1) * dp[i-1][j]) % MOD;
            }
        }

        return (int) dp[n][k];
    }
}
