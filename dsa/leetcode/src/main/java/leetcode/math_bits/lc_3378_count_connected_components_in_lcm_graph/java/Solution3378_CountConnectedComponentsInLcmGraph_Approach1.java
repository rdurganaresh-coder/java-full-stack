package leetcode.math_bits.lc_3378_count_connected_components_in_lcm_graph.java;

// Problem: Count Connected Components in LCM Graph
// Approach 1/2: Java Solution
// Source: https://leetcode.com/problems/count-connected-components-in-lcm-graph/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3378 - Count Connected Components in LCM Graph (Hard)
 *
 * You are given an array of integers nums of size n and a positive integer threshold.
 *
 * There is a graph consisting of n nodes with the i^th node having a value of nums[i]. Two nodes i and j in
 * the graph are connected via an undirected edge if lcm(nums[i], nums[j]) <= threshold.
 *
 * Return the number of connected components in this graph.
 *
 * A connected component is a subgraph of a graph in which there exists a path between any two vertices, and
 * no vertex of the subgraph shares an edge with a vertex outside of the subgraph.
 *
 * The term lcm(a, b) denotes the least common multiple of a and b.
 *
 * Example 1:
 *
 * Input: nums = [2,4,8,3,9], threshold = 5
 *
 * Output: 4
 *
 * Explanation:
 *
 * The four connected components are (2, 4), (3), (8), (9).
 *
 * Example 2:
 *
 * Input: nums = [2,4,8,3,9,12], threshold = 10
 *
 * Output: 2
 *
 * Explanation:
 *
 * The two connected components are (2, 3, 4, 8, 9), and (12).
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^9
 *
 * - All elements of nums are unique.
 *
 * - 1 <= threshold <= 2 * 10^5
 */
public class Solution3378_CountConnectedComponentsInLcmGraph_Approach1 {
    private int[] parent, rank;

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int a, int b) {
        int ra = find(a), rb = find(b);
        if (ra == rb) return;
        if (rank[ra] < rank[rb]) { int t = ra; ra = rb; rb = t; }
        parent[rb] = ra;
        if (rank[ra] == rank[rb]) rank[ra]++;
    }

    public int countComponents(int[] nums, int threshold) {
        parent = new int[threshold + 1];
        rank = new int[threshold + 1];
        for (int i = 0; i <= threshold; i++) parent[i] = i;

        int components = 0;
        for (int a : nums) {
            if (a > threshold) {
                components++; // isolated node
                continue;
            }
            for (int m = 2 * a; m <= threshold; m += a) union(a, m);
        }

        boolean[] seen = new boolean[threshold + 1];
        for (int a : nums) {
            if (a > threshold) continue;
            int r = find(a);
            if (!seen[r]) {
                seen[r] = true;
                components++;
            }
        }
        return components;
    }
}
