package leetcode.binary_search.lc_3152_special_array_ii.java;

// Problem: Special Array II
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/special-array-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3152 - Special Array II (Medium)
 *
 * An array is considered special if every pair of its adjacent elements contains two numbers with different
 * parity.
 *
 * You are given an array of integer nums and a 2D integer matrix queries, where for queries[i] = [from_i,
 * to_i] your task is to check that subarray nums[from_i..to_i] is special or not.
 *
 * Return an array of booleans answer such that answer[i] is true if nums[from_i..to_i] is special.
 *
 * Example 1:
 *
 * Input: nums = [3,4,1,2,6], queries = [[0,4]]
 *
 * Output: [false]
 *
 * Explanation:
 *
 * The subarray is [3,4,1,2,6]. 2 and 6 are both even.
 *
 * Example 2:
 *
 * Input: nums = [4,3,1,6], queries = [[0,2],[2,3]]
 *
 * Output: [false,true]
 *
 * Explanation:
 *
 * - The subarray is [4,3,1]. 3 and 1 are both odd. So the answer to this query is false.
 *
 * - The subarray is [1,6]. There is only one pair: (1,6) and it contains numbers with different parity. So
 * the answer to this query is true.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^5
 *
 * - 1 <= queries.length <= 10^5
 *
 * - queries[i].length == 2
 *
 * - 0 <= queries[i][0] <= queries[i][1] <= nums.length - 1
 */
public class Solution3152_SpecialArrayIi_Approach3 {

    public boolean[] isArraySpecial(int[] nums, int[][] queries) {
        int n = nums.length;
        int[] maxReach = new int[n];

        // Step 1: Compute the maximum reachable index for each starting index from last to first
        maxReach[n - 1] = n - 1; // The last index can only reach itself
        for (int i = n - 2; i >= 0; i--) {
            // Check if adjacent elements have different parity
            if ((nums[i] % 2) != (nums[i + 1] % 2)) {
                maxReach[i] = maxReach[i + 1]; // Extend the reach
            } else {
                maxReach[i] = i; // Can only reach itself
            }
        }

        boolean[] ans = new boolean[queries.length];

        // Step 2: Answer each query based on precomputed 'maxReach'
        for (int i = 0; i < queries.length; i++) {
            int start = queries[i][0];
            int end = queries[i][1];

            // Check if the query range [start, end] lies within the max reachable range
            ans[i] = end <= maxReach[start];
        }

        return ans;
    }
}
