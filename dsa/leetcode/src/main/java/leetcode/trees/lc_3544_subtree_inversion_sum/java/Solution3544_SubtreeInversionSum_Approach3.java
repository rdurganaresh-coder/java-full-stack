package leetcode.trees.lc_3544_subtree_inversion_sum.java;

// Problem: Subtree Inversion Sum
// Approach 3/3: simple easy to understand PostOrder and DP solution.
// Source: https://leetcode.com/problems/subtree-inversion-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3544 - Subtree Inversion Sum (Hard)
 *
 * You are given an undirected tree rooted at node 0, with n nodes numbered from 0 to n - 1. The tree is
 * represented by a 2D integer array edges of length n - 1, where edges[i] = [u_i, v_i] indicates an edge
 * between nodes u_i and v_i.
 *
 * You are also given an integer array nums of length n, where nums[i] represents the value at node i, and
 * an integer k.
 *
 * You may perform inversion operations on a subset of nodes subject to the following rules:
 *
 * -
 *
 * Subtree Inversion Operation:
 *
 * -
 *
 * When you invert a node, every value in the subtree rooted at that node is multiplied by -1.
 *
 * -
 *
 * Distance Constraint on Inversions:
 *
 * -
 *
 * You may only invert a node if it is "sufficiently far" from any other inverted node.
 *
 * -
 *
 * Specifically, if you invert two nodes a and b such that one is an ancestor of the other (i.e., if LCA(a,
 * b) = a or LCA(a, b) = b), then the distance (the number of edges on the unique path between them) must be
 * at least k.
 *
 * Return the maximum possible sum of the tree's node values after applying inversion operations.
 *
 * Example 1:
 *
 * Input: edges = [[0,1],[0,2],[1,3],[1,4],[2,5],[2,6]], nums = [4,-8,-6,3,7,-2,5], k = 2
 *
 * Output: 27
 *
 * Explanation:
 *
 * - Apply inversion operations at nodes 0, 3, 4 and 6.
 *
 * - The final nums array is [-4, 8, 6, 3, 7, 2, 5], and the total sum is 27.
 *
 * Example 2:
 *
 * Input: edges = [[0,1],[1,2],[2,3],[3,4]], nums = [-1,3,-2,4,-5], k = 2
 *
 * Output: 9
 *
 * Explanation:
 *
 * - Apply the inversion operation at node 4.
 *
 * - The final nums array becomes [-1, 3, -2, 4, 5], and the total sum is 9.
 *
 * Example 3:
 *
 * Input: edges = [[0,1],[0,2]], nums = [0,-1,-2], k = 3
 *
 * Output: 3
 *
 * Explanation:
 *
 * Apply inversion operations at nodes 1 and 2.
 *
 * Constraints:
 *
 * - 2 <= n <= 5 * 10^4
 *
 * - edges.length == n - 1
 *
 * - edges[i] = [u_i, v_i]
 *
 * - 0 <= u_i, v_i < n
 *
 * - nums.length == n
 *
 * - -5 * 10^4 <= nums[i] <= 5 * 10^4
 *
 * - 1 <= k <= 50
 *
 * - The input is generated such that edges represents a valid tree.
 */
public class Solution3544_SubtreeInversionSum_Approach3 {
    long dp[][][];
    HashMap<Integer, HashSet<Integer>> adj = new HashMap<>();

    public void postOrder(int i, int nums[], int n, int k) {
        if (adj.get(i) == null || adj.get(i).size() == 0) {
            for (int t = k; t > 0; t--) {
                dp[i][t][0] = nums[i];
                dp[i][t][1] = nums[i];
            }
            dp[i][0][0] = Math.min(nums[i], -nums[i]);
            dp[i][0][1] = Math.max(nums[i], -nums[i]);
            return;
        }
        for (int j : adj.get(i)) {
            postOrder(j, nums, n, k);
            for (int t = k; t > 0; t--) {
                dp[i][t][0] += dp[j][t - 1][0];
                dp[i][t][1] += dp[j][t - 1][1];
            }
            dp[i][0][0] -= dp[j][k][1];
            dp[i][0][1] -= dp[j][k][0];
        }
        dp[i][k][0] += nums[i];
        dp[i][k][1] += nums[i];
        dp[i][0][0] -= nums[i];
        dp[i][0][1] -= nums[i];

        for (int t = k - 1; t > 0; t--) {
            dp[i][t][0] += nums[i];
            dp[i][t][1] += nums[i];
            dp[i][t][0] = Math.min(dp[i][t][0], dp[i][t + 1][0]);
            dp[i][t][1] = Math.max(dp[i][t][1], dp[i][t + 1][1]);
        }
        dp[i][0][0] = Math.min(dp[i][0][0], dp[i][1][0]);
        dp[i][0][1] = Math.max(dp[i][0][1], dp[i][1][1]);
    }

    public long subtreeInversionSum(int[][] edges, int[] nums, int k) {
        if(k==0 || k==1){
            long sum=0;
            for(int i:nums){
                sum+=Math.max(i,-i);
            }
            return sum;
        }
        k -= 1;
        int n=nums.length;
        for (int edge[] : edges) {
            if (adj.get(edge[0]) == null) {
                adj.put(edge[0], new HashSet<Integer>());
            }
            if (adj.get(edge[1]) == null) {
                adj.put(edge[1], new HashSet<Integer>());
            }
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }
        int topo[] = new int[n];
        // int i = 0;
        int c = 0;
        for (int i = 0; i < n; i++) {
            for (int j : adj.get(topo[i])) {
                adj.get(j).remove(topo[i]);
                topo[++c] = j;
            }

        }

        // int n = nums.length;
        dp = new long[n][k + 1][2];
        postOrder(0, nums, n, k);
        // System.out.println(Arrays.deepToString(dp));
        return dp[0][0][1];

    }
}
