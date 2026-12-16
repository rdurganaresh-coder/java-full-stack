package leetcode.dp.lc_3336_find_the_number_of_subsequences_with_equal_gcd.java;

// Problem: Find the Number of Subsequences With Equal GCD
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/find-the-number-of-subsequences-with-equal-gcd/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3336 - Find the Number of Subsequences With Equal GCD (Hard)
 *
 * You are given an integer array nums.
 *
 * Your task is to find the number of pairs of non-empty subsequences (seq1, seq2) of nums that satisfy the
 * following conditions:
 *
 * - The subsequences seq1 and seq2 are disjoint, meaning no index of nums is common between them.
 *
 * - The GCD of the elements of seq1 is equal to the GCD of the elements of seq2.
 *
 * Return the total number of such pairs.
 *
 * Since the answer may be very large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4]
 *
 * Output: 10
 *
 * Explanation:
 *
 * The subsequence pairs which have the GCD of their elements equal to 1 are:
 *
 * - ([1, 2, 3, 4], [1, 2, 3, 4])
 *
 * - ([1, 2, 3, 4], [1, 2, 3, 4])
 *
 * - ([1, 2, 3, 4], [1, 2, 3, 4])
 *
 * - ([1, 2, 3, 4], [1, 2, 3, 4])
 *
 * - ([1, 2, 3, 4], [1, 2, 3, 4])
 *
 * - ([1, 2, 3, 4], [1, 2, 3, 4])
 *
 * - ([1, 2, 3, 4], [1, 2, 3, 4])
 *
 * - ([1, 2, 3, 4], [1, 2, 3, 4])
 *
 * - ([1, 2, 3, 4], [1, 2, 3, 4])
 *
 * - ([1, 2, 3, 4], [1, 2, 3, 4])
 *
 * Example 2:
 *
 * Input: nums = [10,20,30]
 *
 * Output: 2
 *
 * Explanation:
 *
 * The subsequence pairs which have the GCD of their elements equal to 10 are:
 *
 * - ([10, 20, 30], [10, 20, 30])
 *
 * - ([10, 20, 30], [10, 20, 30])
 *
 * Example 3:
 *
 * Input: nums = [1,1,1,1]
 *
 * Output: 50
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 200
 *
 * - 1 <= nums[i] <= 200
 */
public class Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach1 {

    static final int MOD = 1000000007;

    public int subsequencePairCount(int[] nums) {
        int m = 0;
        for (int num : nums) {
            m = Math.max(m, num);
        }

        int[][] dp = new int[m + 1][m + 1];
        dp[0][0] = 1;

        for (int num : nums) {
            int[][] ndp = new int[m + 1][m + 1];
            for (int j = 0; j <= m; j++) {
                int divisor1 = gcd(j, num);
                for (int k = 0; k <= m; k++) {
                    int val = dp[j][k];
                    if (val == 0) {
                        continue;
                    }
                    int divisor2 = gcd(k, num);
                    ndp[j][k] = (ndp[j][k] + val) % MOD;
                    ndp[divisor1][k] = (ndp[divisor1][k] + val) % MOD;
                    ndp[j][divisor2] = (ndp[j][divisor2] + val) % MOD;
                }
            }
            dp = ndp;
        }

        int ans = 0;
        for (int j = 1; j <= m; j++) {
            ans = (ans + dp[j][j]) % MOD;
        }
        return ans;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = a;
            a = b;
            b = temp % b;
        }
        return a;
    }
}
