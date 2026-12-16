package leetcode.trees.lc_3544_subtree_inversion_sum.java;

// Problem: Subtree Inversion Sum
// Approach 2/3: Tree DP | Memoization | Parity and Distance States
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
public class Solution3544_SubtreeInversionSum_Approach2 {
    List<List<Integer>>adj;
    int k;
    int nums[];
    Long dp[][][];
    public Long helper(int node, int par, int parity, int dist){
        
        if(dp[node][parity][dist] != null) return dp[node][parity][dist];
        long yo = Long.MIN_VALUE;
        if(dist >= k){
            int newParity = 1-parity; 
            if((newParity & 1) == 0) yo = nums[node];
            else yo = (-1 * nums[node]);
            for(int neigh : adj.get(node)){
                if(neigh == par) continue;

                yo += helper(neigh, node, newParity, 1);
            }
        }

        long curr = (parity & 1) == 0 ? nums[node] : (-1*nums[node]);
        for(int neigh : adj.get(node)){
            if(neigh == par) continue;
            int newDist = dist == k ? k : dist+1; 
            curr += helper(neigh, node, parity, newDist);
        }

        return dp[node][parity][dist] = Math.max(yo, curr);
    }
    public long subtreeInversionSum(int[][] edges, int[] nums, int k) {
        //eze
        this.nums = nums;
        this.k = k;
        adj = new ArrayList<>();
        for(int i = 0; i < nums.length;i++){
            adj.add(new ArrayList<>());
        }

        for(int edge[] : edges){
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        dp = new Long[nums.length+1][2][k+1];
        for(int i = 0; i <= nums.length;i++){
            for(int j = 0; j < 2 ;j++){
                Arrays.fill(dp[i][j] , null);
            }
        }

        //so the states would be node, parity, dist
        return helper(0, -1, 0, k);
    }
}
