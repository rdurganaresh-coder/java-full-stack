package leetcode.dp.lc_3469_find_minimum_cost_to_remove_array_elements.java;

// Problem: Find Minimum Cost to Remove Array Elements
// Approach 1/3: [C++ & Java & Python] || Simple Memoization
// Source: https://leetcode.com/problems/find-minimum-cost-to-remove-array-elements/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3469 - Find Minimum Cost to Remove Array Elements (Medium)
 *
 * You are given an integer array nums. Your task is to remove all elements from the array by performing one
 * of the following operations at each step until nums is empty:
 *
 * - Choose any two elements from the first three elements of nums and remove them. The cost of this
 * operation is the maximum of the two elements removed.
 *
 * - If fewer than three elements remain in nums, remove all the remaining elements in a single operation.
 * The cost of this operation is the maximum of the remaining elements.
 *
 * Return the minimum cost required to remove all the elements.
 *
 * Example 1:
 *
 * Input: nums = [6,2,8,4]
 *
 * Output: 12
 *
 * Explanation:
 *
 * Initially, nums = [6, 2, 8, 4].
 *
 * - In the first operation, remove nums[0] = 6 and nums[2] = 8 with a cost of max(6, 8) = 8. Now, nums = [2, 4].
 *
 * - In the second operation, remove the remaining elements with a cost of max(2, 4) = 4.
 *
 * The cost to remove all elements is 8 + 4 = 12. This is the minimum cost to remove all elements in nums.
 * Hence, the output is 12.
 *
 * Example 2:
 *
 * Input: nums = [2,1,3,3]
 *
 * Output: 5
 *
 * Explanation:
 *
 * Initially, nums = [2, 1, 3, 3].
 *
 * - In the first operation, remove nums[0] = 2 and nums[1] = 1 with a cost of max(2, 1) = 2. Now, nums = [3, 3].
 *
 * - In the second operation remove the remaining elements with a cost of max(3, 3) = 3.
 *
 * The cost to remove all elements is 2 + 3 = 5. This is the minimum cost to remove all elements in nums.
 * Hence, the output is 5.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 1000
 *
 * - 1 <= nums[i] <= 10^6
 */
public class Solution3469_FindMinimumCostToRemoveArrayElements_Approach1 {
    public int cal(int ext, int ind, int[] nums, int[][] dp) {
        // Single element left
        if (ind == nums.length) return nums[ext];

        // 2 Elements left
        if (ind == nums.length - 1) return Math.max(nums[ext], nums[ind]);

        if (dp[ind][ext] != -1) return dp[ind][ext];

        // Trying all 3 cases of choosing 2 elements
        int f = Math.max(nums[ind], nums[ind + 1]) + cal(ext, ind + 2, nums, dp);
        int s = Math.max(nums[ext], nums[ind + 1]) + cal(ind, ind + 2, nums, dp);
        int t = Math.max(nums[ext], nums[ind]) + cal(ind + 1, ind + 2, nums, dp);

        // Returning min among the 3
        return dp[ind][ext] = Math.min(f, Math.min(s, t));
    }

    public int minCost(int[] nums) {
        int n = nums.length;

        // Memoization Table
        int[][] dp = new int[n + 1][n + 1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return cal(0, 1, nums, dp);
    }
}
