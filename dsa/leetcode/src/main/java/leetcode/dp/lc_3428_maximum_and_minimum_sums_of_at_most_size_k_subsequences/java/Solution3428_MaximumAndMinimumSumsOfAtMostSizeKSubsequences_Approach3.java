package leetcode.dp.lc_3428_maximum_and_minimum_sums_of_at_most_size_k_subsequences.java;

// Problem: Maximum and Minimum Sums of at Most Size K Subsequences
// Approach 3/3: Using nCr with fermats little theoram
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
public class Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach3 {
    static final int mod = 1000000007;
	static int[][] fif = enumFIF(100005, mod);
    public static long nCr(int n, int r, int mod, int[][] fif) {
		if (n < 0 || r < 0 || r > n) return 0;
			return (long) fif[0][n] * fif[1][r] % mod * fif[1][n - r] % mod;
	}

	public static int[][] enumFIF(int n, int mod) {
		int[] f = new int[n + 1];
		int[] invf = new int[n + 1];
		f[0] = 1;
		for (int i = 1; i <= n; i++) {
			f[i] = (int) ((long) f[i - 1] * i % mod);
		}
		long a = f[n];
		long b = mod;
		long p = 1, q = 0;
		while (b > 0) {
			long c = a / b;
			long d;
			d = a;
			a = b;
			b = d % b;
			d = p;
			p = q;
			q = d - c * q;
		}
		invf[n] = (int) (p < 0 ? p + mod : p);
		for (int i = n - 1; i >= 0; i--) {
			invf[i] = (int) ((long) invf[i + 1] * (i + 1) % mod);
		}
		return new int[][]{f, invf};
    }	

	static long pow(long base, long exp) {
        long result = 1;
        while (exp > 0) {
            if (exp % 2 == 1) {
                result = (result * base) % mod;
            }
            base = (base * base) % mod;
            exp /= 2;
        }
        return result;
    }
    public int minMaxSums(int[] nums, int k) {
        long res = 0;
        int n = nums.length;
        Arrays.sort(nums);
        int len = n-1;
        for(int i=0;i<n;i++){
            for(int j=0;j<=Math.min(k-1,len);j++){
                res = (res + (nums[i] * nCr(len, j, mod, fif)) % mod) % mod;
            }
            len--;
        }
        len = n-1;
        for(int i=n-1;i>=0;i--){
            for(int j=0;j<=Math.min(k-1,len);j++){
                res = (res + (nums[i] * nCr(len, j, mod, fif)) % mod) % mod;
            }
            len--;
        }
        
        return (int)res % mod;
    }
}
