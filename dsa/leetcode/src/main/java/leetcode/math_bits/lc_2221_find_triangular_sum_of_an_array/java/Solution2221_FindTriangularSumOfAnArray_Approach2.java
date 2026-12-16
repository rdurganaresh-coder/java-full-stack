package leetcode.math_bits.lc_2221_find_triangular_sum_of_an_array.java;

// Problem: Find Triangular Sum of an Array
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/find-triangular-sum-of-an-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2221 - Find Triangular Sum of an Array (Medium)
 *
 * You are given a 0-indexed integer array nums, where nums[i] is a digit between 0 and 9 (inclusive).
 *
 * The triangular sum of nums is the value of the only element present in nums after the following process
 * terminates:
 *
 * - Let nums comprise of n elements. If n == 1, end the process. Otherwise, create a new 0-indexed integer
 * array newNums of length n - 1.
 *
 * - For each index i, where 0 <= i < n - 1, assign the value of newNums[i] as (nums[i] + nums[i+1]) % 10,
 * where % denotes modulo operator.
 *
 * - Replace the array nums with newNums.
 *
 * - Repeat the entire process starting from step 1.
 *
 * Return the triangular sum of nums.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4,5]
 * Output: 8
 * Explanation:
 * The above diagram depicts the process from which we obtain the triangular sum of the array.
 *
 * Example 2:
 *
 * Input: nums = [5]
 * Output: 5
 * Explanation:
 * Since there is only one element in nums, the triangular sum is the value of that element itself.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 1000
 *
 * - 0 <= nums[i] <= 9
 */
public class Solution2221_FindTriangularSumOfAnArray_Approach2 {
    public int triangularSum(int[] nums) {
        int n = nums.length;
        int n1 = n - 1;

        // Precompute C(n, k) mod 5 for digits 0..4
        int[][] C5 = new int[5][5];
        for (int i = 0; i < 5; ++i) {
            C5[i][0] = 1;
            C5[i][i] = 1;
            for (int j = 1; j < i; ++j) {
                C5[i][j] = (C5[i - 1][j - 1] + C5[i - 1][j]) % 5;
            }
        }

        int ans = 0;

        for (int i = 0; i <= n1; ++i) {
            int a2 = combMod2(n1, i);
            int a5 = combMod5(n1, i, C5);

            // Combine via CRT
            int coeffMod10 = (5 * a2 + 6 * a5) % 10;

            ans = (ans + coeffMod10 * (nums[i] % 10)) % 10;
        }

        return ans;
    }

    private int combMod2(int n, int k) {
        while (n > 0 || k > 0) {
            int nb = n & 1, kb = k & 1;
            if (kb > nb) return 0;
            n >>= 1; k >>= 1;
        }
        return 1;
    }

    private int combMod5(int n, int k, int[][] C5) {
        int res = 1;
        while (n > 0 || k > 0) {
            int nd = n % 5;
            int kd = k % 5;
            if (kd > nd) return 0;
            res = (res * C5[nd][kd]) % 5;
            n /= 5; k /= 5;
        }
        return res;
    }
}
