package leetcode.heaps.lc_3266_final_array_state_after_k_multiplication_operations_ii.java;

// Problem: Final Array State After K Multiplication Operations II
// Approach 2/3: 🚀 [Java] Heap + Modular Exponentiation | O(N log N log max) | Can't simulate 10⁹ ops 🧠
// Source: https://leetcode.com/problems/final-array-state-after-k-multiplication-operations-ii/

import java.util.*;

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
public class Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach2 {
    static final int MOD = 1_000_000_007;

    public int[] getFinalState(int[] nums, int k, int multiplier) {
        int n = nums.length;
        if (multiplier == 1) {
            int[] ans = new int[n];
            for (int i = 0; i < n; i++) ans[i] = (int) (nums[i] % MOD);
            return ans;
        }

        long maxVal = 0;
        for (int x : nums) maxVal = Math.max(maxVal, x);

        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) ->
            a[0] != b[0] ? Long.compare(a[0], b[0]) : Long.compare(a[1], b[1]));

        long[] vals = new long[n];
        for (int i = 0; i < n; i++) {
            vals[i] = nums[i];
            pq.offer(new long[]{vals[i], i});
        }

        while (k > 0 && pq.peek()[0] < maxVal) {
            long[] top = pq.poll();
            int idx = (int) top[1];
            vals[idx] *= multiplier;
            pq.offer(new long[]{vals[idx], idx});
            k--;
        }

        if (k == 0) {
            int[] ans = new int[n];
            for (int i = 0; i < n; i++) ans[i] = (int) (vals[i] % MOD);
            return ans;
        }

        long fullRounds = (long) k / n;
        long extra = (long) k % n;

        long powFull = modPow(multiplier, fullRounds, MOD);
        long powExtra = modPow(multiplier, fullRounds + 1, MOD);

        boolean[] getExtra = new boolean[n];
        for (int i = 0; i < extra; i++) {
            long[] top = pq.poll();
            getExtra[(int) top[1]] = true;
        }

        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            long v = vals[i] % MOD;
            ans[i] = (int) (v * (getExtra[i] ? powExtra : powFull) % MOD);
        }
        return ans;
    }

    long modPow(long base, long exp, long mod) {
        base %= mod;
        long result = 1;
        while (exp > 0) {
            if ((exp & 1) == 1) result = result * base % mod;
            base = base * base % mod;
            exp >>= 1;
        }
        return result;
    }
}
