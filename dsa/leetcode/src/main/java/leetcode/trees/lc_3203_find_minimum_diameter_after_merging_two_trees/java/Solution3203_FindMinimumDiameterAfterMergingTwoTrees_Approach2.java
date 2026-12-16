package leetcode.trees.lc_3203_find_minimum_diameter_after_merging_two_trees.java;

// Problem: Find Minimum Diameter After Merging Two Trees
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/find-minimum-diameter-after-merging-two-trees/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3203 - Find Minimum Diameter After Merging Two Trees (Hard)
 *
 * There exist two undirected trees with n and m nodes, numbered from 0 to n - 1 and from 0 to m - 1,
 * respectively. You are given two 2D integer arrays edges1 and edges2 of lengths n - 1 and m - 1,
 * respectively, where edges1[i] = [a_i, b_i] indicates that there is an edge between nodes a_i and b_i in
 * the first tree and edges2[i] = [u_i, v_i] indicates that there is an edge between nodes u_i and v_i in
 * the second tree.
 *
 * You must connect one node from the first tree with another node from the second tree with an edge.
 *
 * Return the minimum possible diameter of the resulting tree.
 *
 * The diameter of a tree is the length of the longest path between any two nodes in the tree.
 *
 * Example 1:
 *
 * Input: edges1 = [[0,1],[0,2],[0,3]], edges2 = [[0,1]]
 *
 * Output: 3
 *
 * Explanation:
 *
 * We can obtain a tree of diameter 3 by connecting node 0 from the first tree with any node from the second
 * tree.
 *
 * Example 2:
 *
 * Input: edges1 = [[0,1],[0,2],[0,3],[2,4],[2,5],[3,6],[2,7]], edges2 =
 * [[0,1],[0,2],[0,3],[2,4],[2,5],[3,6],[2,7]]
 *
 * Output: 5
 *
 * Explanation:
 *
 * We can obtain a tree of diameter 5 by connecting node 0 from the first tree with node 0 from the second tree.
 *
 * Constraints:
 *
 * - 1 <= n, m <= 10^5
 *
 * - edges1.length == n - 1
 *
 * - edges2.length == m - 1
 *
 * - edges1[i].length == edges2[i].length == 2
 *
 * - edges1[i] = [a_i, b_i]
 *
 * - 0 <= a_i, b_i < n
 *
 * - edges2[i] = [u_i, v_i]
 *
 * - 0 <= u_i, v_i < m
 *
 * - The input is generated such that edges1 and edges2 represent valid trees.
 */
public class Solution3203_FindMinimumDiameterAfterMergingTwoTrees_Approach2 {

    public int minimumDiameterAfterMerge(int[][] edges1, int[][] edges2) {
        // Calculate the number of nodes for each tree (number of edges + 1)
        int n = edges1.length + 1;
        int m = edges2.length + 1;

        // Build adjacency lists for both trees
        List<List<Integer>> adjList1 = buildAdjList(n, edges1);
        List<List<Integer>> adjList2 = buildAdjList(m, edges2);

        // Calculate the diameter of both trees
        int diameter1 = findDiameter(adjList1, 0, -1).getFirst(); // Start DFS for Tree 1
        int diameter2 = findDiameter(adjList2, 0, -1).getFirst(); // Start DFS for Tree 2

        // Calculate the diameter of the combined tree
        int combinedDiameter =
            (int) Math.ceil(diameter1 / 2.0) +
            (int) Math.ceil(diameter2 / 2.0) +
            1;

        // Return the maximum diameter among the two trees and the combined tree
        return Math.max(Math.max(diameter1, diameter2), combinedDiameter);
    }

    // Helper function to build an adjacency list from an edge list
    private List<List<Integer>> buildAdjList(int size, int[][] edges) {
        List<List<Integer>> adjList = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            adjList.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            adjList.get(edge[0]).add(edge[1]);
            adjList.get(edge[1]).add(edge[0]);
        }
        return adjList;
    }

    // Helper function to find the diameter of a tree
    // Returns the diameter and the depth of the node's subtree
    private Pair findDiameter(
        List<List<Integer>> adjList,
        int node,
        int parent
    ) {
        int maxDepth1 = 0, maxDepth2 = 0; // Tracks the two largest depths from the current node
        int diameter = 0; // Tracks the diameter of the subtree

        for (int neighbor : adjList.get(node)) {
            if (neighbor == parent) continue; // Skip the parent to avoid cycles

            // Recursively calculate the diameter and depth of the neighbor's subtree
            Pair result = findDiameter(adjList, neighbor, node);
            int childDiameter = result.getFirst();
            int depth = result.getSecond() + 1; // Increment depth to include edge to neighbor

            // Update the maximum diameter of the subtree
            diameter = Math.max(diameter, childDiameter);

            // Update the two largest depths from the current node
            if (depth > maxDepth1) {
                maxDepth2 = maxDepth1;
                maxDepth1 = depth;
            } else if (depth > maxDepth2) {
                maxDepth2 = depth;
            }
        }

        // Update the diameter to include the path through the current node
        diameter = Math.max(diameter, maxDepth1 + maxDepth2);

        // Return the diameter and the longest depth
        return new Pair(diameter, maxDepth1);
    }

    // Simple Pair class for storing results of the findDiameter function
    class Pair {

        private int first;
        private int second;

        public Pair(int first, int second) {
            this.first = first;
            this.second = second;
        }

        public int getFirst() {
            return first;
        }

        public int getSecond() {
            return second;
        }
    }
}
