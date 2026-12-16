package leetcode.math_bits.lc_3395_subsequences_with_a_unique_middle_mode_i.java;

// Problem: Subsequences with a Unique Middle Mode I
// Approach 2/3: Java Solution
// Source: https://leetcode.com/problems/subsequences-with-a-unique-middle-mode-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3395 - Subsequences with a Unique Middle Mode I (Hard)
 *
 * Given an integer array nums, find the number of subsequences of size 5 of nums with a unique middle mode.
 *
 * Since the answer may be very large, return it modulo 10^9 + 7.
 *
 * A mode of a sequence of numbers is defined as the element that appears the maximum number of times in the
 * sequence.
 *
 * A sequence of numbers contains a unique mode if it has only one mode.
 *
 * A sequence of numbers seq of size 5 contains a unique middle mode if the middle element (seq[2]) is a
 * unique mode.
 *
 * Example 1:
 *
 * Input: nums = [1,1,1,1,1,1]
 *
 * Output: 6
 *
 * Explanation:
 *
 * [1, 1, 1, 1, 1] is the only subsequence of size 5 that can be formed, and it has a unique middle mode of
 * 1. This subsequence can be formed in 6 different ways, so the output is 6.
 *
 * Example 2:
 *
 * Input: nums = [1,2,2,3,3,4]
 *
 * Output: 4
 *
 * Explanation:
 *
 * [1, 2, 2, 3, 4] and [1, 2, 3, 3, 4] each have a unique middle mode because the number at index 2 has the
 * greatest frequency in the subsequence. [1, 2, 2, 3, 3] does not have a unique middle mode because 2 and 3
 * appear twice.
 *
 * Example 3:
 *
 * Input: nums = [0,1,2,3,4,5,6,7,8]
 *
 * Output: 0
 *
 * Explanation:
 *
 * There is no subsequence of length 5 with a unique middle mode.
 *
 * Constraints:
 *
 * - 5 <= nums.length <= 1000
 *
 * - -10^9 <= nums[i] <= 10^9
 */
public class Solution3395_SubsequencesWithAUniqueMiddleModeI_Approach2 {
    static final long MOD = 1_000_000_007L;

    private static long c2(long x) {
        return x < 2 ? 0 : x * (x - 1) / 2;
    }

    private static long comb(long x, int k) {
        if (k == 0) return 1;
        if (k == 1) return x;
        return c2(x);
    }

    public int subsequencesWithMiddleMode(int[] nums) {
        int n = nums.length;

        // Coordinate compression
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int D = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) sorted[D++] = sorted[i];
        }
        int[] id = new int[n];
        for (int i = 0; i < n; i++) id[i] = Arrays.binarySearch(sorted, 0, D, nums[i]);

        long[] cntL = new long[D], cntR = new long[D];
        for (int v : id) cntR[v]++;

        long s2L = 0, s2R = 0;
        for (int v = 0; v < D; v++) s2R += c2(cntR[v]);

        long ans = 0;

        for (int i = 0; i < n; i++) {
            int x = id[i];

            // Remove nums[i] from the right side
            s2R -= c2(cntR[x]);
            cntR[x]--;
            s2R += c2(cntR[x]);

            long L = i, R = n - 1 - i;
            long lx = cntL[x], rx = cntR[x];
            long Lnx = L - lx, Rnx = R - rx;
            long s2Lnx = s2L - c2(lx), s2Rnx = s2R - c2(rx);

            long res = 0;

            // c >= 3: at least two extra copies of x
            for (int a = 0; a <= 2; a++) {
                for (int b = 0; b <= 2; b++) {
                    if (a + b < 2) continue;
                    long left = comb(lx, a) * comb(Lnx, 2 - a) % MOD;
                    long right = comb(rx, b) * comb(Rnx, 2 - b) % MOD;
                    res = (res + left * right) % MOD;
                }
            }

            // c = 2: exactly one extra copy of x, other three values distinct
            if (lx > 0 || rx > 0) {
                long sumA = 0, sumB = 0;
                for (int y = 0; y < D; y++) {
                    if (y == x) continue;
                    long Ly = cntL[y], Ry = cntR[y];
                    if (Ly > 0) {
                        long pairs = c2(Rnx - Ry) - s2Rnx + c2(Ry);
                        sumA = (sumA + Ly * pairs) % MOD;
                    }
                    if (Ry > 0) {
                        long pairs = c2(Lnx - Ly) - s2Lnx + c2(Ly);
                        sumB = (sumB + Ry * pairs) % MOD;
                    }
                }
                res = (res + lx % MOD * sumA + rx % MOD * sumB) % MOD;
            }

            ans = (ans + res) % MOD;

            // Add nums[i] to the left side
            s2L -= c2(cntL[x]);
            cntL[x]++;
            s2L += c2(cntL[x]);
        }

        return (int) ans;
    }
}
