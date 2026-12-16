package leetcode.trees.lc_3486_longest_special_path_ii.java;

// Problem: Longest Special Path II
// Approach 1/3: Not Quite a Sliding Window | Prefix Sum | 54ms Beats 100% (With Picture to Prove it)
// Source: https://leetcode.com/problems/longest-special-path-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3486 - Longest Special Path II (Hard)
 *
 * You are given an undirected tree rooted at node 0, with n nodes numbered from 0 to n - 1. This is
 * represented by a 2D array edges of length n - 1, where edges[i] = [u_i, v_i, length_i] indicates an edge
 * between nodes u_i and v_i with length length_i. You are also given an integer array nums, where nums[i]
 * represents the value at node i.
 *
 * A special path is defined as a downward path from an ancestor node to a descendant node in which all node
 * values are distinct, except for at most one value that may appear twice.
 *
 * Return an array result of size 2, where result[0] is the length of the longest special path, and
 * result[1] is the minimum number of nodes in all possible longest special paths.
 *
 * Example 1:
 *
 * Input: edges = [[0,1,1],[1,2,3],[1,3,1],[2,4,6],[4,7,2],[3,5,2],[3,6,5],[6,8,3]], nums = [1,1,0,3,1,2,1,1,0]
 *
 * Output: [9,3]
 *
 * Explanation:
 *
 * In the image below, nodes are colored by their corresponding values in nums.
 *
 * The longest special paths are 1 -> 2 -> 4 and 1 -> 3 -> 6 -> 8, both having a length of 9. The minimum
 * number of nodes across all longest special paths is 3.
 *
 * Example 2:
 *
 * Input: edges = [[1,0,3],[0,2,4],[0,3,5]], nums = [1,1,0,2]
 *
 * Output: [5,2]
 *
 * Explanation:
 *
 * The longest path is 0 -> 3 consisting of 2 nodes with a length of 5.
 *
 * Constraints:
 *
 * - 2 <= n <= 5 * 10^4
 *
 * - edges.length == n - 1
 *
 * - edges[i].length == 3
 *
 * - 0 <= u_i, v_i < n
 *
 * - 1 <= length_i <= 10^3
 *
 * - nums.length == n
 *
 * - 0 <= nums[i] <= 5 * 10^4
 *
 * - The input is generated such that edges represents a valid tree.
 */
public class Solution3486_LongestSpecialPathIi_Approach1 {
    private ArrayList<int[]>[] adj;
    private static final int[][] map = new int[50001][2]; //reuse this map for efficiency
    private int[] nums;
    private int minCount = 1, maxLength = 0;
    public int[] longestSpecialPath(int[][] edges, int[] nums) {
        int n = edges.length + 1, max = 0;
        this.adj = new ArrayList[n];
        this.nums = nums;
        for(int i = 0; i < n; i++) { //clear all related map entries
            adj[i] = new ArrayList<>();
            map[nums[i]][0] = 0;
            map[nums[i]][1] = 0;
        }
        for(int[] edge : edges) { //build adj list
            int a = edge[0], b = edge[1], c = edge[2];
            adj[a].add(new int[] {b, c});
            adj[b].add(new int[] {a, c});
        }
        dfs(0, 0, new int[2], new int[2]);
        return new int[] {maxLength, minCount};
    }
    private void dfs(int index, int parent, int[] pathStart, int[] duplicate) {
        int num = nums[index];
        int[] current = map[nums[parent]], prev = map[num]; //map[num] = {prevNumSum, prevNumDepth}
        
        if(prev[1] < duplicate[1]) { //if the previous occurrence of the current number came before the previous duplicate number, the current path must start directly after the previous occurrence
            if(prev[0] > pathStart[0]) pathStart = prev;
        }else { //otherwise, the previous duplicate number came first and the path starts directly after it, and the path now contains 2 copies of the current number, making it our new duplicate
            if(duplicate[0] > pathStart[0]) pathStart = duplicate;
            duplicate = prev;
        }

        //track global best path
        //totalMaxLength = max(totalMaxLength, currentLength - pathStartLength)
        if(current[0] - pathStart[0] > maxLength) {
            maxLength = current[0] - pathStart[0];
            minCount = current[1] - pathStart[1] + 1;
        }else if(current[0] - pathStart[0] == maxLength && current[1] - pathStart[1] + 1 < minCount) minCount = current[1] - pathStart[1] + 1;

        //backtracking
        map[num] = new int[] {0, current[1] + 1};
        for(int[] next : adj[index]) {
            if(next[0] == parent) continue;
            map[num][0] = current[0] + next[1];
            dfs(next[0], index, pathStart, duplicate);
        }
        map[num] = prev;
    }
}
