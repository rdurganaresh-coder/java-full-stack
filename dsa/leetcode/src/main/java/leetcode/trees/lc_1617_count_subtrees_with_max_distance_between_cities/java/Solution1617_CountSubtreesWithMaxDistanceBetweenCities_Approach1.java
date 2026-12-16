package leetcode.trees.lc_1617_count_subtrees_with_max_distance_between_cities.java;

// Problem: Count Subtrees With Max Distance Between Cities
// Approach 1/2: 4/7/26 - BFS + Bitmask
// Source: https://leetcode.com/problems/count-subtrees-with-max-distance-between-cities/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1617 - Count Subtrees With Max Distance Between Cities (Hard)
 *
 * There are n cities numbered from 1 to n. You are given an array edges of size n-1, where edges[i] = [u_i,
 * v_i] represents a bidirectional edge between cities u_i and v_i. There exists a unique path between each
 * pair of cities. In other words, the cities form a tree.
 *
 * A subtree is a subset of cities where every city is reachable from every other city in the subset, where
 * the path between each pair passes through only the cities from the subset. Two subtrees are different if
 * there is a city in one subtree that is not present in the other.
 *
 * For each d from 1 to n-1, find the number of subtrees in which the maximum distance between any two
 * cities in the subtree is equal to d.
 *
 * Return an array of size n-1 where the d^th element (1-indexed) is the number of subtrees in which the
 * maximum distance between any two cities is equal to d.
 *
 * Notice that the distance between the two cities is the number of edges in the path between them.
 *
 * Example 1:
 *
 * Input: n = 4, edges = [[1,2],[2,3],[2,4]]
 * Output: [3,4,0]
 * Explanation:
 * The subtrees with subsets {1,2}, {2,3} and {2,4} have a max distance of 1.
 * The subtrees with subsets {1,2,3}, {1,2,4}, {2,3,4} and {1,2,3,4} have a max distance of 2.
 * No subtree has two nodes where the max distance between them is 3.
 *
 * Example 2:
 *
 * Input: n = 2, edges = [[1,2]]
 * Output: [1]
 *
 * Example 3:
 *
 * Input: n = 3, edges = [[1,2],[2,3]]
 * Output: [2,1]
 *
 * Constraints:
 *
 * - 2 <= n <= 15
 *
 * - edges.length == n-1
 *
 * - edges[i].length == 2
 *
 * - 1 <= u_i, v_i <= n
 *
 * - All pairs (u_i, v_i) are distinct.
 */
public class Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach1 {

    // Intuition:
    // Since n <= 15, we can enumerate every possible subset of nodes using a bitmask.
    // For each subset, we need to:
    // 1. Check if the selected nodes form a connected subgraph.
    // 2. If connected, compute its diameter.
    //
    // To avoid repeatedly computing shortest paths for every subset,
    // we first precompute the distance between every pair of nodes
    // by running a BFS from each node.
    //
    // Then for every connected subset, the diameter is simply the
    // maximum precomputed distance among all pairs of selected nodes.
    //
    // Time Complexity:
    // Precomputing distances : O(n^2)
    // Enumerating subsets    : O(2^n * n^2)
    // Overall                : O(2^n * n^2)
    //
    // Space Complexity: O(n^2)

    List<Integer> adj[];

    public int[] countSubgraphsForEachDiameter(int n, int[][] edges) {

        // Build the adjacency list of the tree.
        adj = new ArrayList[n];
        for (int i = 0; i < n; i++)
            adj[i] = new ArrayList<>();

        for (int e[] : edges) {
            int u = e[0] - 1, v = e[1] - 1;
            adj[u].add(v);
            adj[v].add(u);
        }

        // dist[i][j] = shortest distance between nodes i and j.
        // Since the graph is a tree, running BFS from every node
        // computes all pairwise distances.
        int dist[][] = new int[n][n];

        for (int i = 0; i < n; i++)
            Arrays.fill(dist[i], -1);

        for (int i = 0; i < n; i++) {
            dist[i][i] = 0;

            Queue<int[]> q = new LinkedList<>();
            q.offer(new int[]{i, -1, 0});

            while (!q.isEmpty()) {
                int arr[] = q.poll();
                int u = arr[0], p = arr[1], d = arr[2];

                for (int v : adj[u]) {
                    if (v == p)
                        continue;

                    dist[i][v] = d + 1;
                    q.offer(new int[]{v, u, d + 1});
                }
            }
        }

        // res[d - 1] stores the number of connected subgraphs
        // having diameter d.
        int res[] = new int[n - 1];

        // Enumerate every non-empty subset of nodes.
        for (int mask = 1; mask < (1 << n); mask++) {

            boolean nodes[] = new boolean[n];
            int start = n;
            int count = 0;

            // Decode the bitmask.
            // Also remember one selected node to start the BFS.
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    nodes[i] = true;
                    start = Math.min(start, i);
                    count++;
                }
            }

            // Check whether the selected nodes form a connected subgraph.
            Queue<Integer> q = new LinkedList<>();
            Set<Integer> visited = new HashSet<>();

            visited.add(start);
            q.offer(start);

            while (!q.isEmpty()) {
                int u = q.poll();

                for (int v : adj[u]) {
                    if (nodes[v] && !visited.contains(v)) {
                        visited.add(v);
                        q.offer(v);
                    }
                }
            }

            // Ignore disconnected subsets.
            if (visited.size() != count)
                continue;

            // Compute the diameter by taking the maximum distance
            // among every pair of selected nodes.
            int maxD = 0;

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (nodes[i] && nodes[j]) {
                        maxD = Math.max(maxD, dist[i][j]);
                    }
                }
            }

            // Diameter 0 corresponds to a single-node subset,
            // which is not counted in the answer.
            if (maxD >= 1)
                res[maxD - 1]++;
        }

        return res;
    }
}
