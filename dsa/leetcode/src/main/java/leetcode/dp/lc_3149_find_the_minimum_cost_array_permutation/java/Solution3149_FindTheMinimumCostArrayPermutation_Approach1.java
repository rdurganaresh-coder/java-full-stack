package leetcode.dp.lc_3149_find_the_minimum_cost_array_permutation.java;

// Problem: Find the Minimum Cost Array Permutation
// Approach 1/2: Leetcode 3149 (backtracking)
// Source: https://leetcode.com/problems/find-the-minimum-cost-array-permutation/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3149 - Find the Minimum Cost Array Permutation (Hard)
 *
 * You are given an array nums which is a permutation of [0, 1, 2, ..., n - 1]. The score of any permutation
 * of [0, 1, 2, ..., n - 1] named perm is defined as:
 *
 * score(perm) = |perm[0] - nums[perm[1]]| + |perm[1] - nums[perm[2]]| + ... + |perm[n - 1] - nums[perm[0]]|
 *
 * Return the permutation perm which has the minimum possible score. If multiple permutations exist with
 * this score, return the one that is lexicographically smallest among them.
 *
 * Example 1:
 *
 * Input: nums = [1,0,2]
 *
 * Output: [0,1,2]
 *
 * Explanation:
 *
 * The lexicographically smallest permutation with minimum cost is [0,1,2]. The cost of this permutation is
 * |0 - 0| + |1 - 2| + |2 - 1| = 2.
 *
 * Example 2:
 *
 * Input: nums = [0,2,1]
 *
 * Output: [0,2,1]
 *
 * Explanation:
 *
 * The lexicographically smallest permutation with minimum cost is [0,2,1]. The cost of this permutation is
 * |0 - 1| + |2 - 2| + |1 - 0| = 2.
 *
 * Constraints:
 *
 * - 2 <= n == nums.length <= 14
 *
 * - nums is a permutation of [0, 1, 2, ..., n - 1].
 */
public class Solution3149_FindTheMinimumCostArrayPermutation_Approach1 {
    int n;
    int minsum = Integer.MAX_VALUE;
    int[] result;

    public int[] findPermutation(int[] nums) {
        n = nums.length;
        boolean[] visited = new boolean[n];
        int[] temp = new int[n];

        temp[0] = 0;     
        visited[0] = true;

        backtrack(nums, visited, temp, 1, 0);
        return result;       
    }

    private void backtrack(int[] nums, boolean[] visited, int[] temp, int idx, int sum) {

        if (sum >= minsum) return;

        if (idx == n) {
            sum += Math.abs(temp[n - 1] - nums[temp[0]]); 
            if (sum < minsum) {
                minsum = sum;
                result = temp.clone();
            }
            return;
        }

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                visited[i] = true;
                temp[idx] = i;

                int cost = Math.abs(temp[idx - 1] - nums[temp[idx]]);
                backtrack(nums, visited, temp, idx + 1, sum + cost);

                visited[i] = false;
            }
        }
    }
}
