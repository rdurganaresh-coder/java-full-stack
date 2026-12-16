package leetcode.dp.lc_2320_count_number_of_ways_to_place_houses.java;

// Problem: Count Number of Ways to Place Houses
// Approach 1/1: 🧠Top-Down DP 🔥 (Memoization) | 🚀 O(n) Solution | Java || Python || JS || C++
// Source: https://leetcode.com/problems/count-number-of-ways-to-place-houses/

import java.util.*;

import java.util.Arrays; // Needed for Arrays.fill

/**
 * [PROBLEM STATEMENT]
 * #2320 - Count Number of Ways to Place Houses (Medium)
 *
 * There is a street with n * 2 plots, where there are n plots on each side of the street. The plots on each
 * side are numbered from 1 to n. On each plot, a house can be placed.
 *
 * Return the number of ways houses can be placed such that no two houses are adjacent to each other on the
 * same side of the street. Since the answer may be very large, return it modulo 10^9 + 7.
 *
 * Note that if a house is placed on the i^th plot on one side of the street, a house can also be placed on
 * the i^th plot on the other side of the street.
 *
 * Example 1:
 *
 * Input: n = 1
 * Output: 4
 * Explanation:
 * Possible arrangements:
 * 1. All plots are empty.
 * 2. A house is placed on one side of the street.
 * 3. A house is placed on the other side of the street.
 * 4. Two houses are placed, one on each side of the street.
 *
 * Example 2:
 *
 * Input: n = 2
 * Output: 9
 * Explanation: The 9 possible arrangements are shown in the diagram above.
 *
 * Constraints:
 *
 * - 1 <= n <= 10^4
 */
public class Solution2320_CountNumberOfWaysToPlaceHouses {
    // MOD constant is static and public as per common competitive programming practice
    public static long MOD = 1_000_000_007; 

    // Helper method to calculate ways for one side of length n_val
    // dp array is passed to this method for memoization
    public long helper(int n_val, long[] dp){
        if(n_val == 1) return 2; // Base case: 1 plot, 2 ways (H, E)
        if(n_val == 2) return 3; // Base case: 2 plots, 3 ways (HE, EH, EE)

        if(dp[n_val] != -1) return dp[n_val]; // Return memoized result if available

        // Recurrence relation: dp[n_val] = dp[n_val-1] + dp[n_val-2]
        dp[n_val] = (helper(n_val - 1, dp) + helper(n_val - 2, dp)) % MOD;

        return dp[n_val];
    }

    public int countHousePlacements(int n) {
        // Initialize dp array with -1 to signify uncomputed states
        long[] dp = new long[n + 1];
        Arrays.fill(dp, -1);
        
        // Calculate ways for one side of length n
        long k = helper(n, dp);
        
        // Total ways for two independent sides is (k * k)
        long ans = (k * k) % MOD;
        return (int) ans; // Cast result to int as required by function signature
    }
}
