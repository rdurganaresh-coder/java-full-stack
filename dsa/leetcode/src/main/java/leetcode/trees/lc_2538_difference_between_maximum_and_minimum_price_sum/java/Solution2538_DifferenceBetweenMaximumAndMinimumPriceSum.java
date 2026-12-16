package leetcode.trees.lc_2538_difference_between_maximum_and_minimum_price_sum.java;

// Problem: Difference Between Maximum and Minimum Price Sum
// Approach 1/1: Pure Recursion: Tree Diameter
// Source: https://leetcode.com/problems/difference-between-maximum-and-minimum-price-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2538 - Difference Between Maximum and Minimum Price Sum (Hard)
 *
 * There exists an undirected and initially unrooted tree with n nodes indexed from 0 to n - 1. You are
 * given the integer n and a 2D integer array edges of length n - 1, where edges[i] = [a_i, b_i] indicates
 * that there is an edge between nodes a_i and b_i in the tree.
 *
 * Each node has an associated price. You are given an integer array price, where price[i] is the price of
 * the i^th node.
 *
 * The price sum of a given path is the sum of the prices of all nodes lying on that path.
 *
 * The tree can be rooted at any node root of your choice. The incurred cost after choosing root is the
 * difference between the maximum and minimum price sum amongst all paths starting at root.
 *
 * Return the maximum possible cost amongst all possible root choices.
 *
 * Example 1:
 *
 * Input: n = 6, edges = [[0,1],[1,2],[1,3],[3,4],[3,5]], price = [9,8,7,6,10,5]
 * Output: 24
 * Explanation: The diagram above denotes the tree after rooting it at node 2. The first part (colored in
 * red) shows the path with the maximum price sum. The second part (colored in blue) shows the path with the
 * minimum price sum.
 * - The first path contains nodes [2,1,3,4]: the prices are [7,8,6,10], and the sum of the prices is 31.
 * - The second path contains the node [2] with the price [7].
 * The difference between the maximum and minimum price sum is 24. It can be proved that 24 is the maximum cost.
 *
 * Example 2:
 *
 * Input: n = 3, edges = [[0,1],[1,2]], price = [1,1,1]
 * Output: 2
 * Explanation: The diagram above denotes the tree after rooting it at node 0. The first part (colored in
 * red) shows the path with the maximum price sum. The second part (colored in blue) shows the path with the
 * minimum price sum.
 * - The first path contains nodes [0,1,2]: the prices are [1,1,1], and the sum of the prices is 3.
 * - The second path contains node [0] with a price [1].
 * The difference between the maximum and minimum price sum is 2. It can be proved that 2 is the maximum cost.
 *
 * Constraints:
 *
 * - 1 <= n <= 10^5
 *
 * - edges.length == n - 1
 *
 * - 0 <= a_i, b_i <= n - 1
 *
 * - edges represents a valid tree.
 *
 * - price.length == n
 *
 * - 1 <= price[i] <= 10^5
 */
public class Solution2538_DifferenceBetweenMaximumAndMinimumPriceSum {
    public long maxOutput(int n, int[][] edges, int[] price) {
        List<List<Integer>> graph = buildGraph(edges);
        long[] result = new long[]{0};
        recursion(0, -1, graph, price, result);
        return result[0];
    }

    private MaxDownInfo recursion(
        int node, int prev, List<List<Integer>> graph, int[] price,
        long[] result
    ) {
        // initialize
        long withLeaf = price[node];
        long withoutLeaf = 0;

        // subproblems & recursion rule
        for (int nei: graph.get(node)) {
            if (nei == prev) continue;

            MaxDownInfo info = recursion(nei, node, graph, price, result);
            long childWithLeaf = info.withLeaf;
            long childWithoutLeaf = info.withoutLeaf;

            // update result
            result[0] = Math.max(result[0], withLeaf + childWithoutLeaf);
            result[0] = Math.max(result[0], withoutLeaf + childWithLeaf);

            // update curr node's info
            withLeaf = Math.max(withLeaf, price[node] + childWithLeaf);
            withoutLeaf = Math.max(withoutLeaf, price[node] + childWithoutLeaf);
        }

        return new MaxDownInfo(withLeaf, withoutLeaf);
    }

    private List<List<Integer>> buildGraph(int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < edges.length + 1; i++)
            graph.add(new ArrayList<>());

        for (int[] edge: edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        return graph;
    }
}

class MaxDownInfo {
    long withLeaf;
    long withoutLeaf;

    public MaxDownInfo(long l1, long l2) {
        this.withLeaf = l1;
        this.withoutLeaf = l2;
    }
}
