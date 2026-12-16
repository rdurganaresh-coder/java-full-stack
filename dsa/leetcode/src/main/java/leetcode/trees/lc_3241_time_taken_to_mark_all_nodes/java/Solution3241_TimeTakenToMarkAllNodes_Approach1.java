package leetcode.trees.lc_3241_time_taken_to_mark_all_nodes.java;

// Problem: Time Taken to Mark All Nodes
// Approach 1/2: DP + Tree || 2 Times DFS || Java, Python, C++ || Farthest and Second Farthest || O(n)
// Source: https://leetcode.com/problems/time-taken-to-mark-all-nodes/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3241 - Time Taken to Mark All Nodes (Hard)
 *
 * There exists an undirected tree with n nodes numbered 0 to n - 1. You are given a 2D integer array edges
 * of length n - 1, where edges[i] = [u_i, v_i] indicates that there is an edge between nodes u_i and v_i in
 * the tree.
 *
 * Initially, all nodes are unmarked. For each node i:
 *
 * - If i is odd, the node will get marked at time x if there is at least one node adjacent to it which was
 * marked at time x - 1.
 *
 * - If i is even, the node will get marked at time x if there is at least one node adjacent to it which was
 * marked at time x - 2.
 *
 * Return an array times where times[i] is the time when all nodes get marked in the tree, if you mark node
 * i at time t = 0.
 *
 * Note that the answer for each times[i] is independent, i.e. when you mark node i all other nodes are unmarked.
 *
 * Example 1:
 *
 * Input: edges = [[0,1],[0,2]]
 *
 * Output: [2,4,3]
 *
 * Explanation:
 *
 * - For i = 0:
 *
 * - Node 1 is marked at t = 1, and Node 2 at t = 2.
 *
 * - For i = 1:
 *
 * - Node 0 is marked at t = 2, and Node 2 at t = 4.
 *
 * - For i = 2:
 *
 * - Node 0 is marked at t = 2, and Node 1 at t = 3.
 *
 * Example 2:
 *
 * Input: edges = [[0,1]]
 *
 * Output: [1,2]
 *
 * Explanation:
 *
 * - For i = 0:
 *
 * - Node 1 is marked at t = 1.
 *
 * - For i = 1:
 *
 * - Node 0 is marked at t = 2.
 *
 * Example 3:
 *
 * Input: edges = [[2,4],[0,1],[2,3],[0,2]]
 *
 * Output: [4,6,3,5,5]
 *
 * Explanation:
 *
 * Constraints:
 *
 * - 2 <= n <= 10^5
 *
 * - edges.length == n - 1
 *
 * - edges[i].length == 2
 *
 * - 0 <= edges[i][0], edges[i][1] <= n - 1
 *
 * - The input is generated such that edges represents a valid tree.
 */
public class Solution3241_TimeTakenToMarkAllNodes_Approach1 {
    // Adjacency list to store the tree structure
    List<List<Integer>> adj;
    // 2D array to store marking time for each node
    int[][] time;
    // Variable to track whether the current node is odd
    boolean isOdd = false;

    public int[] timeTaken(int[][] edges) {
        int n = edges.length + 1; // Since there are (n-1) edges in a tree with n nodes
        adj = new ArrayList<>();
        time = new int[n][3]; // Stores {max time, second max time, child contributing to max}

        // Initialize adjacency list
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Build adjacency list from the given edges
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        // Step 1: Perform a bottom-up DFS to compute downward marking times
        computeDownwardMarkingTimes(0, -1);

        // Step 2: Perform a top-down DFS to compute final marking times
        int[] ans = new int[n];
        ans[0] = time[0][0]; // Root node marking time
        computeFinalMarkingTimes(0, -1, ans);

        return ans;
    }

    /**
     * First DFS (Bottom-Up)
     * Computes the marking time from child nodes to parent.
     * Stores the longest and second longest marking times for each node.
     */
    private int computeDownwardMarkingTimes(int node, int parent) {
        int[] temp = new int[3];
        temp[2] = -1; // Initialize to -1 (no child contributing yet)

        for (int neighbor : adj.get(node)) {
            if (neighbor == parent) continue; // Skip parent node to prevent cycles

            int newPath = computeDownwardMarkingTimes(neighbor, node) + (isOdd ? 1 : 2);

            // Update the longest and second longest marking times for the node
            if (temp[0] < newPath) {
                temp[1] = temp[0]; // Update second max time
                temp[0] = newPath; // Update max time
                temp[2] = neighbor; // Store the child contributing to max time
            } else if (temp[1] < newPath) {
                temp[1] = newPath; // Update second max time
            }
        }

        isOdd = node % 2 == 1; // Update odd/even status
        time[node] = temp;
        return Math.max(temp[0], temp[1]);
    }

    /**
     * Second DFS (Top-Down)
     * Adjusts marking times considering parent contributions.
     */
    private void computeFinalMarkingTimes(int node, int parent, int[] ans) {
        for (int neighbor : adj.get(node)) {
            if (neighbor == parent) continue; // Skip parent node

            // Compute marking time considering parent contribution
            int newPath;
            if (time[node][2] == neighbor) {
                newPath = time[node][1] + (node % 2 == 0 ? 2 : 1);
            } else {
                newPath = time[node][0] + (node % 2 == 0 ? 2 : 1);
            }

            ans[neighbor] = Math.max(time[neighbor][0], newPath);

            // Update the longest and second longest marking times for the node
            if (time[neighbor][0] < newPath) {
                time[neighbor][1] = time[neighbor][0]; // Update second max time
                time[neighbor][0] = newPath; // Update max time
                time[neighbor][2] = node; // Store the child contributing to max time
            } else if (time[neighbor][1] < newPath) {
                time[neighbor][1] = newPath; // Update second max time
            }

            // Recursive call for the child node
            computeFinalMarkingTimes(neighbor, node, ans);
        }
    }
}
