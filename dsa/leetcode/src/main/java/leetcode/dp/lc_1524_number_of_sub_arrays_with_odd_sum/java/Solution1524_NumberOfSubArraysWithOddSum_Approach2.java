package leetcode.dp.lc_1524_number_of_sub_arrays_with_odd_sum.java;

// Problem: Number of Sub-arrays With Odd Sum
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/number-of-sub-arrays-with-odd-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1524 - Number of Sub-arrays With Odd Sum (Medium)
 *
 * Given an array of integers arr, return the number of subarrays with an odd sum.
 *
 * Since the answer can be very large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: arr = [1,3,5]
 * Output: 4
 * Explanation: All subarrays are [[1],[1,3],[1,3,5],[3],[3,5],[5]]
 * All sub-arrays sum are [1,4,9,3,8,5].
 * Odd sums are [1,9,3,5] so the answer is 4.
 *
 * Example 2:
 *
 * Input: arr = [2,4,6]
 * Output: 0
 * Explanation: All subarrays are [[2],[2,4],[2,4,6],[4],[4,6],[6]]
 * All sub-arrays sum are [2,6,12,4,10,6].
 * All sub-arrays have even sum and the answer is 0.
 *
 * Example 3:
 *
 * Input: arr = [1,2,3,4,5,6,7]
 * Output: 16
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 10^5
 *
 * - 1 <= arr[i] <= 100
 */
public class Solution1524_NumberOfSubArraysWithOddSum_Approach2 {

    public int numOfSubarrays(int[] arr) {
        final int MOD = 1_000_000_007;
        int n = arr.length;
        
        // dp to track counts for even and odd sum subarrays
        int[][] dp = new int[2][2];
        
        // Stores the final count of subarrays with an odd sum
        int count = dp[1][0];
        
        for (int i = 0; i < n; i++) {
            // Alternates between 0 and 1 for even/odd index tracking
            int idx = i & 1;
            // Determines if the current element is odd (1) or even (0)
            int parity = arr[i] & 1;
            
            // If the current element is odd, it contributes to odd subarrays
            // If the current element is even, it contributes to even subarrays
            dp[parity][idx] = (1 + dp[0][1 - idx]) % MOD;
            dp[1 - parity][idx] = dp[1][1 - idx] % MOD;
            
            // Accumulate the count of odd subarrays
            count = (count + dp[1][idx]) % MOD;
        }
        return count;
    }
}
