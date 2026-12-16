package leetcode.trees.lc_2440_create_components_with_same_value.java;

// Problem: Create Components With Same Value
// Approach 2/3: Easy Solution || Beginner understandable solution 
// Source: https://leetcode.com/problems/create-components-with-same-value/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2440 - Create Components With Same Value (Hard)
 *
 * There is an undirected tree with n nodes labeled from 0 to n - 1.
 *
 * You are given a 0-indexed integer array nums of length n where nums[i] represents the value of the i^th
 * node. You are also given a 2D integer array edges of length n - 1 where edges[i] = [a_i, b_i] indicates
 * that there is an edge between nodes a_i and b_i in the tree.
 *
 * You are allowed to delete some edges, splitting the tree into multiple connected components. Let the
 * value of a component be the sum of all nums[i] for which node i is in the component.
 *
 * Return the maximum number of edges you can delete, such that every connected component in the tree has
 * the same value.
 *
 * Example 1:
 *
 * Input: nums = [6,2,2,2,6], edges = [[0,1],[1,2],[1,3],[3,4]]
 * Output: 2
 * Explanation: The above figure shows how we can delete the edges [0,1] and [3,4]. The created components
 * are nodes [0], [1,2,3] and [4]. The sum of the values in each component equals 6. It can be proven that
 * no better deletion exists, so the answer is 2.
 *
 * Example 2:
 *
 * Input: nums = [2], edges = []
 * Output: 0
 * Explanation: There are no edges to be deleted.
 *
 * Constraints:
 *
 * - 1 <= n <= 2 * 10^4
 *
 * - nums.length == n
 *
 * - 1 <= nums[i] <= 50
 *
 * - edges.length == n - 1
 *
 * - edges[i].length == 2
 *
 * - 0 <= edges[i][0], edges[i][1] <= n - 1
 *
 * - edges represents a valid tree.
 */
public class Solution2440_CreateComponentsWithSameValue_Approach2 {
    int[] nums;

    public int componentValue(int[] nums, int[][] edges) {
        int n = nums.length;
        this.nums = nums;

        // Build graph
        List<Integer>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int[] e : edges) {
            graph[e[0]].add(e[1]);
            graph[e[1]].add(e[0]);
        }

        // Compute total sum
        int sum = 0;
        for (int v : nums) sum += v;

        // Try maximum possible components (k = n → 1)
        for (int k = n; k > 0; k--) {
            if (sum % k != 0) continue;

            int target = sum / k;
            int ans = helper(graph, 0, -1, target);

            // Successful split
            if (ans == 0) return k - 1;
        }# Intuition
<!-- Describe your first thoughts on how to solve this problem. -->

# Approach
<!-- Describe your approach to solving the problem. -->

# Complexity
- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
…        if(sum == target) return 0;
        return sum;
    }
}
