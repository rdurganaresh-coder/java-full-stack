package leetcode.dp.lc_3428_maximum_and_minimum_sums_of_at_most_size_k_subsequences.java;

// Problem: Maximum and Minimum Sums of at Most Size K Subsequences
// Approach 1/3: Detailed Solution for Java Guys 📝
// Source: https://leetcode.com/problems/maximum-and-minimum-sums-of-at-most-size-k-subsequences/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3428 - Maximum and Minimum Sums of at Most Size K Subsequences (Medium)
 *
 * You are given an integer array nums and a positive integer k. Return the sum of the maximum and minimum
 * elements of all subsequences of nums with at most k elements.
 *
 * Since the answer may be very large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3], k = 2
 *
 * Output: 24
 *
 * Explanation:
 *
 * The subsequences of nums with at most 2 elements are:
 *
 * Subsequence  |
 * Minimum |
 * Maximum |
 * Sum |
 *
 * [1] |
 * 1 |
 * 1 |
 * 2 |
 *
 * [2] |
 * 2 |
 * 2 |
 * 4 |
 *
 * [3] |
 * 3 |
 * 3 |
 * 6 |
 *
 * [1, 2] |
 * 1 |
 * 2 |
 * 3 |
 *
 * [1, 3] |
 * 1 |
 * 3 |
 * 4 |
 *
 * [2, 3] |
 * 2 |
 * 3 |
 * 5 |
 *
 * Final Total |
 *   |
 *   |
 * 24 |
 *
 * The output would be 24.
 *
 * Example 2:
 *
 * Input: nums = [5,0,6], k = 1
 *
 * Output: 22
 *
 * Explanation:
 *
 * For subsequences with exactly 1 element, the minimum and maximum values are the element itself.
 * Therefore, the total is 5 + 5 + 0 + 0 + 6 + 6 = 22.
 *
 * Example 3:
 *
 * Input: nums = [1,1,1], k = 2
 *
 * Output: 12
 *
 * Explanation:
 *
 * The subsequences [1, 1] and [1] each appear 3 times. For all of them, the minimum and maximum are both 1.
 * Thus, the total is 12.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 0 <= nums[i] <= 10^9
 *
 * - 1 <= k <= min(70, nums.length)
 */
public class Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach1 {
    static final int mod = (int) 1e9 + 7;
    static long[] fact;
    static long[] inv;
    
    static void precomputeFactorials(int n) {
        fact = new long[n + 1];
        inv = new long[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; i++) {
            fact[i] = (fact[i - 1] * i) % mod;
        }
        inv[n] = power(fact[n], mod - 2, mod);
        for (int i = n - 1; i >= 0; i--) {
            inv[i] = (inv[i + 1] * (i + 1)) % mod;
        }
    }
    
    static long power(long a, long b, int m) {
        long val = 1;
        a = a % m;
        while (b > 0) {
            if ((b & 1) == 1) val = (val * a) % m;
            b = b >> 1;
            a = (a * a) % m;
        }
        return val;
    }
    
    static long nCr(int n, int r) {
        if (r < 0 || r > n) return 0;
        return (fact[n] * inv[r] % mod * inv[n - r]) % mod;
    }
    
    public int minMaxSums(int[] nums, int k) {
        int n = nums.length;
        Arrays.sort(nums);
        precomputeFactorials(n);
        
        long sum = 0;
        for (int i = 0; i < n; i++) {
            long val = 0;
            int a = i;
            int b = n - 1 - i;
            
            for (int j = 0; j < k && j <= a; j++) {
                val = (val + nCr(a, j)) % mod;
            }
            sum = (sum + (val * nums[i]) % mod) % mod;
            
            val = 0;
            for (int j = 0; j < k && j <= b; j++) {
                val = (val + nCr(b, j)) % mod;
            }
            sum = (sum + (val * nums[i]) % mod) % mod;
        }
        
        return (int) sum;
    }
}
