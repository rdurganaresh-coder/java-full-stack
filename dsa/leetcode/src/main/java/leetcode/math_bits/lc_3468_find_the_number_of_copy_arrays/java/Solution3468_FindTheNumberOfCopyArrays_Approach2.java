package leetcode.math_bits.lc_3468_find_the_number_of_copy_arrays.java;

// Problem: Find the Number of Copy Arrays
// Approach 2/3: ✅EASY 100% BEATS🔥||💡EXPLAIN FOR BEGINNERS || 🌟JAVA | 🌟C++ | 🌟C | 🌟Python | 🌟Python3
// Source: https://leetcode.com/problems/find-the-number-of-copy-arrays/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3468 - Find the Number of Copy Arrays (Medium)
 *
 * You are given an array original of length n and a 2D array bounds of length n x 2, where bounds[i] =
 * [u_i, v_i].
 *
 * You need to find the number of possible arrays copy of length n such that:
 *
 * - (copy[i] - copy[i - 1]) == (original[i] - original[i - 1]) for 1 <= i <= n - 1.
 *
 * - u_i <= copy[i] <= v_i for 0 <= i <= n - 1.
 *
 * Return the number of such arrays.
 *
 * Example 1:
 *
 * Input: original = [1,2,3,4], bounds = [[1,2],[2,3],[3,4],[4,5]]
 *
 * Output: 2
 *
 * Explanation:
 *
 * The possible arrays are:
 *
 * - [1, 2, 3, 4]
 *
 * - [2, 3, 4, 5]
 *
 * Example 2:
 *
 * Input: original = [1,2,3,4], bounds = [[1,10],[2,9],[3,8],[4,7]]
 *
 * Output: 4
 *
 * Explanation:
 *
 * The possible arrays are:
 *
 * - [1, 2, 3, 4]
 *
 * - [2, 3, 4, 5]
 *
 * - [3, 4, 5, 6]
 *
 * - [4, 5, 6, 7]
 *
 * Example 3:
 *
 * Input: original = [1,2,1,2], bounds = [[1,1],[2,3],[3,3],[2,3]]
 *
 * Output: 0
 *
 * Explanation:
 *
 * No array is possible.
 *
 * Constraints:
 *
 * - 2 <= n == original.length <= 10^5
 *
 * - 1 <= original[i] <= 10^9
 *
 * - bounds.length == n
 *
 * - bounds[i].length == 2
 *
 * - 1 <= bounds[i][0] <= bounds[i][1] <= 10^9
 */
public class Solution3468_FindTheNumberOfCopyArrays_Approach2 {
    public int countArrays(int[] org, int[][] bnds) {
        int n = org.length;
        
        // Initialize the range of possible values for copy[0]
        int left = bnds[0][0]; // Minimum possible value for copy[0]
        int right = bnds[0][1]; // Maximum possible value for copy[0]

        // Iterate over the array and adjust the valid range based on constraints
        for (int i = 1; i < n; i++) {
            int diff = org[i] - org[0]; // Compute difference relative to original[0]
            
            // Update left bound: copy[i] = copy[0] + diff must be at least bnds[i][0]
            left = Math.max(left, bnds[i][0] - diff);
            
            // Update right bound: copy[i] = copy[0] + diff must be at most bnds[i][1]
            right = Math.min(right, bnds[i][1] - diff);
        }

        // If left is greater than right, no valid array exists
        return (left <= right) ? right - left + 1 : 0;
    }
}
