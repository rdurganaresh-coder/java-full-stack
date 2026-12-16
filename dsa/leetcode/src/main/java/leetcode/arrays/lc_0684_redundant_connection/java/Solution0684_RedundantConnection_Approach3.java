package leetcode.arrays.lc_0684_redundant_connection.java;

// Problem: Redundant Connection
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/redundant-connection/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #684 - Redundant Connection (Medium)
 *
 * In this problem, a tree is an undirected graph that is connected and has no cycles.
 *
 * You are given a graph that started as a tree with n nodes labeled from 1 to n, with one additional edge
 * added. The added edge has two different vertices chosen from 1 to n, and was not an edge that already
 * existed. The graph is represented as an array edges of length n where edges[i] = [a_i, b_i] indicates
 * that there is an edge between nodes a_i and b_i in the graph.
 *
 * Return an edge that can be removed so that the resulting graph is a tree of n nodes. If there are
 * multiple answers, return the answer that occurs last in the input.
 *
 * Example 1:
 *
 * Input: edges = [[1,2],[1,3],[2,3]]
 * Output: [2,3]
 *
 * Example 2:
 *
 * Input: edges = [[1,2],[2,3],[3,4],[1,4],[1,5]]
 * Output: [1,4]
 *
 * Constraints:
 *
 * - n == edges.length
 *
 * - 3 <= n <= 1000
 *
 * - edges[i].length == 2
 *
 * - 1 <= a_i < b_i <= edges.length
 *
 * - a_i != b_i
 *
 * - There are no repeated edges.
 *
 * - The given graph is connected.
 */
public class Solution0684_RedundantConnection_Approach3 {

    class DSU {

        private int N;
        private int[] size;
        private int[] representative;

        // Initialize DSU class, size of each component will be one and each node
        // will be representative of it's own.
        public DSU(int N) {
            this.N = N;
            size = new int[N];
            representative = new int[N];

            for (int node = 0; node < N; node++) {
                size[node] = 1;
                representative[node] = node;
            }
        }

        // Returns the ultimate representative of the node.
        public int find(int node) {
            if (representative[node] == node) {
                return node;
            }

            return representative[node] = find(representative[node]);
        }

        // Returns true if node nodeOne and nodeTwo belong to different component and update the
        // representatives accordingly, otherwise returns false.
        public boolean doUnion(int nodeOne, int nodeTwo) {
            nodeOne = find(nodeOne);
            nodeTwo = find(nodeTwo);

            if (nodeOne == nodeTwo) {
                return false;
            } else {
                if (size[nodeOne] > size[nodeTwo]) {
                    representative[nodeTwo] = nodeOne;
                    size[nodeOne] += size[nodeTwo];
                } else {
                    representative[nodeOne] = nodeTwo;
                    size[nodeTwo] += size[nodeOne];
                }
                return true;
            }
        }
    }

    public int[] findRedundantConnection(int[][] edges) {
        int N = edges.length;

        DSU dsu = new DSU(N);
        for (int[] edge : edges) {
            // If union returns false, we know the nodes are already connected
            // and hence we can return this edge.
            if (!dsu.doUnion(edge[0] - 1, edge[1] - 1)) {
                return edge;
            }
        }

        return new int[] {}; // This line should theoretically never be reached
    }
}
