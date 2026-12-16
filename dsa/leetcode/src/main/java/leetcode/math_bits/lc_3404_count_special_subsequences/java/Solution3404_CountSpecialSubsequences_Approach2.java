package leetcode.math_bits.lc_3404_count_special_subsequences.java;

// Problem: Count Special Subsequences
// Approach 2/3: 🔥Beats 100 % 🔥 | Sliding Window | ✔️ Most Optimized Solution ✔️ |
// Source: https://leetcode.com/problems/count-special-subsequences/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3404 - Count Special Subsequences (Medium)
 *
 * You are given an array nums consisting of positive integers.
 *
 * A special subsequence is defined as a subsequence of length 4, represented by indices (p, q, r, s), where
 * p < q < r < s. This subsequence must satisfy the following conditions:
 *
 * - nums[p] * nums[r] == nums[q] * nums[s]
 *
 * - There must be at least one element between each pair of indices. In other words, q - p > 1, r - q > 1
 * and s - r > 1.
 *
 * Return the number of different special subsequences in nums.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4,3,6,1]
 *
 * Output: 1
 *
 * Explanation:
 *
 * There is one special subsequence in nums.
 *
 * - (p, q, r, s) = (0, 2, 4, 6):
 *
 * - This corresponds to elements (1, 3, 3, 1).
 *
 * - nums[p] * nums[r] = nums[0] * nums[4] = 1 * 3 = 3
 *
 * - nums[q] * nums[s] = nums[2] * nums[6] = 3 * 1 = 3
 *
 * Example 2:
 *
 * Input: nums = [3,4,3,4,3,4,3,4]
 *
 * Output: 3
 *
 * Explanation:
 *
 * There are three special subsequences in nums.
 *
 * - (p, q, r, s) = (0, 2, 4, 6):
 *
 * - This corresponds to elements (3, 3, 3, 3).
 *
 * - nums[p] * nums[r] = nums[0] * nums[4] = 3 * 3 = 9
 *
 * - nums[q] * nums[s] = nums[2] * nums[6] = 3 * 3 = 9
 *
 * - (p, q, r, s) = (1, 3, 5, 7):
 *
 * - This corresponds to elements (4, 4, 4, 4).
 *
 * - nums[p] * nums[r] = nums[1] * nums[5] = 4 * 4 = 16
 *
 * - nums[q] * nums[s] = nums[3] * nums[7] = 4 * 4 = 16
 *
 * - (p, q, r, s) = (0, 2, 5, 7):
 *
 * - This corresponds to elements (3, 3, 4, 4).
 *
 * - nums[p] * nums[r] = nums[0] * nums[5] = 3 * 4 = 12
 *
 * - nums[q] * nums[s] = nums[2] * nums[7] = 3 * 4 = 12
 *
 * Constraints:
 *
 * - 7 <= nums.length <= 1000
 *
 * - 1 <= nums[i] <= 1000
 */
public class Solution3404_CountSpecialSubsequences_Approach2
{
    // GCD memoization table
    private int[][] gcdMemo;

    public Solution3404_CountSpecialSubsequences_Approach2()
    {
        // Step 1: Initialize the GCD memoization table with -1
        gcdMemo = new int[1001][1001];
        for (int[] row : gcdMemo)
        {
            Arrays.fill(row, -1); // Fill with -1 to signify uncomputed values
        }
    }

    // Step 2: Define a memoized GCD function
    private int memoizedGCD(int a, int b)
    {
        if (a == 0)
        {
            return b; // Base case: GCD of (0, b) is b
        }
        if (b == 0)
        {
            return a; // Base case: GCD of (a, 0) is a
        }
        if (gcdMemo[a][b] != -1)
        {
            return gcdMemo[a][b];
        }

        return gcdMemo[a][b] = memoizedGCD(b, a % b); // Compute and store the result
    }

    // Step 3: Normalize a pair (x, y) to its smallest ratio using GCD
    private int[] normalize(int x, int y)
    {
        int gcd = memoizedGCD(x, y); // Compute the GCD of x and y
        return new int[]{x / gcd, y / gcd}; // Return the reduced pair
    }

    public long numberOfSubsequences(int[] nums)
    {
        int n = nums.length; // Step 4: Length of the input array
        if (n == 0)
        {
            return 0; // Handle edge case for an empty array
        }

        int maxVal = Arrays.stream(nums).max().orElse(0);
        Map<String, Integer> pairCount = new HashMap<>();
        long result = 0;
        int q = 0; 

        // Step 5: Outer loop to iterate over all possible values of r
        for (int r = 0; r < n; ++r)
        {
            // Step 6: Move q to r - 1 and count all valid pairs (nums[p], nums[q])
            while (q + 1 < r)
            {
                for (int p = 0; p < q - 1; ++p)
                {
                    int[] key = normalize(nums[p], nums[q]); // Normalize (nums[p], nums[q])
                    String keyString = key[0] + "," + key[1]; // Convert normalized pair to string
                    pairCount.put(keyString, pairCount.getOrDefault(keyString, 0) + 1); // Update frequency
                }
                ++q; // Move q forward
            }

            // Step 7: Count matching pairs for s > r + 1
            for (int s = r + 2; s < n; ++s)
            {
                int[] key = normalize(nums[s], nums[r]); 
                String keyString = key[0] + "," + key[1]; 
                result += pairCount.getOrDefault(keyString, 0);
            }
        }

        return result;
    }
}
