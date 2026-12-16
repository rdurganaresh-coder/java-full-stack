package leetcode.heaps.lc_3266_final_array_state_after_k_multiplication_operations_ii.java;

// Problem: Final Array State After K Multiplication Operations II
// Approach 3/3: Java Solution
// Source: https://leetcode.com/problems/final-array-state-after-k-multiplication-operations-ii/

import java.util.*;

import java.util.Arrays;

/**
 * [PROBLEM STATEMENT]
 * #3266 - Final Array State After K Multiplication Operations II (Hard)
 *
 * You are given an integer array nums, an integer k, and an integer multiplier.
 *
 * You need to perform k operations on nums. In each operation:
 *
 * - Find the minimum value x in nums. If there are multiple occurrences of the minimum value, select the
 * one that appears first.
 *
 * - Replace the selected minimum value x with x * multiplier.
 *
 * After the k operations, apply modulo 10^9 + 7 to every value in nums.
 *
 * Return an integer array denoting the final state of nums after performing all k operations and then
 * applying the modulo.
 *
 * Example 1:
 *
 * Input: nums = [2,1,3,5,6], k = 5, multiplier = 2
 *
 * Output: [8,4,6,5,6]
 *
 * Explanation:
 *
 * Operation |
 * Result |
 *
 * After operation 1 |
 * [2, 2, 3, 5, 6] |
 *
 * After operation 2 |
 * [4, 2, 3, 5, 6] |
 *
 * After operation 3 |
 * [4, 4, 3, 5, 6] |
 *
 * After operation 4 |
 * [4, 4, 6, 5, 6] |
 *
 * After operation 5 |
 * [8, 4, 6, 5, 6] |
 *
 * After applying modulo |
 * [8, 4, 6, 5, 6] |
 *
 * Example 2:
 *
 * Input: nums = [100000,2000], k = 2, multiplier = 1000000
 *
 * Output: [999999307,999999993]
 *
 * Explanation:
 *
 * Operation |
 * Result |
 *
 * After operation 1 |
 * [100000, 2000000000] |
 *
 * After operation 2 |
 * [100000000000, 2000000000] |
 *
 * After applying modulo |
 * [999999307, 999999993] |
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^4
 *
 * - 1 <= nums[i] <= 10^9
 *
 * - 1 <= k <= 10^9
 *
 * - 1 <= multiplier <= 10^6
 */
public class Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach3 {
    public int[] getFinalState(int[] nums, int k, int multiplier) {
        if (multiplier == 1) return nums;
        final long MOD = 1_000_000_007L;
        final long m = multiplier;
        final int n = nums.length;

        int mx = 0;
        for (int x : nums) if (x > mx) mx = x;

        // Total operations needed to bring every element into (mx/m, mx]
        long[] enc = new long[n];
        long total = 0;
        for (int i = 0; i < n; i++) {
            long v = nums[i];
            while (v * m <= mx) { v *= m; total++; }
            enc[i] = (v << 14) | i;          // value <= 1e9, index < 2^14
        }

        if (k >= total) {
            // Warm-up completes fully; the rest goes round-robin
            Arrays.sort(enc);
            long rem = k - total;
            long full = rem / n;
            int extra = (int) (rem % n);

            long p = 1, b = m;               // p = m^full mod MOD
            for (long e = full; e > 0; e >>= 1) {
                if ((e & 1) == 1) p = p * b % MOD;
                b = b * b % MOD;
            }
            long p1 = p * m % MOD;           // m^(full+1)

            for (int j = 0; j < n; j++) {
                long e = enc[j];
                nums[(int) (e & 16383)] = (int) ((e >>> 14) * (j < extra ? p1 : p) % MOD);
            }
            return nums;
        }

        // k < total: simulate exactly k operations on a primitive heap
        long[] h = enc;
        for (int i = 0; i < n; i++) h[i] = ((long) nums[i] << 14) | i;
        for (int i = (n >> 1) - 1; i >= 0; i--) siftDown(h, i, n);

        while (k-- > 0) {
            long top = h[0];
            h[0] = (((top >>> 14) * m) << 14) | (top & 16383);
            siftDown(h, 0, n);
        }
        for (int i = 0; i < n; i++) {
            long e = h[i];
            nums[(int) (e & 16383)] = (int) (e >>> 14);   // values <= 1e9 < MOD
        }
        return nums;
    }

    private static void siftDown(long[] h, int i, int n) {
        long x = h[i];
        int half = n >> 1;
        while (i < half) {
            int c = (i << 1) + 1;
            if (c + 1 < n && h[c + 1] < h[c]) c++;
            if (x <= h[c]) break;
            h[i] = h[c];
            i = c;
        }
        h[i] = x;
    }
}
