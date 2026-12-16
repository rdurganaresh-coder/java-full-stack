package leetcode.trees.lc_3515_shortest_path_in_a_weighted_tree.java;

// Problem: Shortest Path in a Weighted Tree
// Approach 3/3: ✅ Detailed explanation | Java
// Source: https://leetcode.com/problems/shortest-path-in-a-weighted-tree/

import java.util.*;

class FenwickTree {
    private int size;
    private long[] tree;

    public FenwickTree(int size) {
        this.size = size;
        this.tree = new long[size + 1];
    }

    public void update(int index, long delta) {
        for (; index <= size; index += index & -index) {
            tree[index] += delta;
        }
    }

    public long query(int index) {
        long sum = 0;
        for (; index > 0; index -= index & -index) {
            sum += tree[index];
        }
        return sum;
    }
}

class Tree {
    private int n;
    private List<List<int[]>> adj;
    private int[] tin, tout, parent, depth;
    private long[] rootDistance;
    private int timer;

    public Tree(int n) {
        this.n = n;
        this.adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        this.tin = new int[n + 1];
        this.tout = new int[n + 1];
        this.parent = new int[n + 1];
        this.depth = new int[n + 1];
        this.rootDistance = new long[n + 1];
    }

    public void addEdge(int u, int v, int w) {
        adj.get(u).add(new int[] { v, w });
        adj.get(v).add(new int[] { u, w });
    }

    public void initialize(int root) {
        this.timer = 0;
        dfs(root, 0, 0L);
    }

    private void dfs(int u, int p, long dist) {
        parent[u] = p;
        rootDistance[u] = dist;
        tin[u] = ++timer;
        depth[u] = depth[p] + 1;

        for (int[] edge : adj.get(u)) {
            int v = edge[0], w = edge[1];
            if (v != p) {
                dfs(v, u, dist + w);
            }
        }

        tout[u] = timer;
    }

    public int getInTime(int u) {
        return tin[u];
    }

    public int getOutTime(int u) {
        return tout[u];
    }

    public long getRootDistance(int u) {
        return rootDistance[u];
    }

    public int getParent(int u) {
        return parent[u];
    }

    // New method to get edges for a node
    public List<int[]> getEdges(int u) {
        return adj.get(u);
    }
}

/**
 * [PROBLEM STATEMENT]
 * #3515 - Shortest Path in a Weighted Tree (Hard)
 *
 * You are given an integer n and an undirected, weighted tree rooted at node 1 with n nodes numbered from 1
 * to n. This is represented by a 2D array edges of length n - 1, where edges[i] = [u_i, v_i, w_i] indicates
 * an undirected edge from node u_i to v_i with weight w_i.
 *
 * You are also given a 2D integer array queries of length q, where each queries[i] is either:
 *
 * - [1, u, v, w'] - Update the weight of the edge between nodes u and v to w', where (u, v) is guaranteed
 * to be an edge present in edges.
 *
 * - [2, x] - Compute the shortest path distance from the root node 1 to node x.
 *
 * Return an integer array answer, where answer[i] is the shortest path distance from node 1 to x for the
 * i^th query of [2, x].
 *
 * Example 1:
 *
 * Input: n = 2, edges = [[1,2,7]], queries = [[2,2],[1,1,2,4],[2,2]]
 *
 * Output: [7,4]
 *
 * Explanation:
 *
 * - Query [2, 2]: The shortest path from root node 1 to node 2 is 7.
 *
 * - Query [1, 1, 2, 4]: The weight of edge (1, 2) changes from 7 to 4.
 *
 * - Query [2, 2]: The shortest path from root node 1 to node 2 is 4.
 *
 * Example 2:
 *
 * Input: n = 3, edges = [[1,2,2],[1,3,4]], queries = [[2,1],[2,3],[1,1,3,7],[2,2],[2,3]]
 *
 * Output: [0,4,2,7]
 *
 * Explanation:
 *
 * - Query [2, 1]: The shortest path from root node 1 to node 1 is 0.
 *
 * - Query [2, 3]: The shortest path from root node 1 to node 3 is 4.
 *
 * - Query [1, 1, 3, 7]: The weight of edge (1, 3) changes from 4 to 7.
 *
 * - Query [2, 2]: The shortest path from root node 1 to node 2 is 2.
 *
 * - Query [2, 3]: The shortest path from root node 1 to node 3 is 7.
 *
 * Example 3:
 *
 * Input: n = 4, edges = [[1,2,2],[2,3,1],[3,4,5]], queries = [[2,4],[2,3],[1,2,3,3],[2,2],[2,3]]
 *
 * Output: [8,3,2,5]
 *
 * Explanation:
 *
 * - Query [2, 4]: The shortest path from root node 1 to node 4 consists of edges (1, 2), (2, 3), and (3, 4)
 * with weights 2 + 1 + 5 = 8.
 *
 * - Query [2, 3]: The shortest path from root node 1 to node 3 consists of edges (1, 2) and (2, 3) with
 * weights 2 + 1 = 3.
 *
 * - Query [1, 2, 3, 3]: The weight of edge (2, 3) changes from 1 to 3.
 *
 * - Query [2, 2]: The shortest path from root node 1 to node 2 is 2.
 *
 * - Query [2, 3]: The shortest path from root node 1 to node 3 consists of edges (1, 2) and (2, 3) with
 * updated weights 2 + 3 = 5.
 *
 * Constraints:
 *
 * - 1 <= n <= 10^5
 *
 * - edges.length == n - 1
 *
 * - edges[i] == [u_i, v_i, w_i]
 *
 * - 1 <= u_i, v_i <= n
 *
 * - 1 <= w_i <= 10^4
 *
 * - The input is generated such that edges represents a valid tree.
 *
 * - 1 <= queries.length == q <= 10^5
 *
 * - queries[i].length == 2 or 4
 *
 * - queries[i] == [1, u, v, w'] or,
 *
 * - queries[i] == [2, x]
 *
 * - 1 <= u, v, x <= n
 *
 * - (u, v) is always an edge from edges.
 *
 * - 1 <= w' <= 10^4
 */
public class Solution3515_ShortestPathInAWeightedTree_Approach3 {
    public int[] treeQueries(int n, int[][] edges, int[][] queries) {
        Tree tree = new Tree(n);

        // Build the tree
        for (int[] edge : edges) {
            tree.addEdge(edge[0], edge[1], edge[2]);
        }
        tree.initialize(1);

        FenwickTree fenwick = new FenwickTree(tree.getOutTime(1));
        int[] upEdgeWeight = new int[n + 1];

        // Initialize upEdgeWeight array using the new getEdges method
        for (int u = 2; u <= n; u++) {
            for (int[] edge : tree.getEdges(u)) {
                if (edge[0] == tree.getParent(u)) {
                    upEdgeWeight[u] = edge[1];
                    break;
                }
            }
        }

        List<Integer> result = new ArrayList<>();

        for (int[] query : queries) {
            if (query[0] == 1) {
                // Update operation
                int u = query[1], v = query[2], newWeight = query[3];
                int child = (tree.getParent(u) == v) ? u : v;

                long delta = newWeight - upEdgeWeight[child];
                fenwick.update(tree.getInTime(child), delta);
                fenwick.update(tree.getOutTime(child) + 1, -delta);
                upEdgeWeight[child] = newWeight;
            } else {
                // Query operation
                int u = query[1];
                long currentDistance = tree.getRootDistance(u) + fenwick.query(tree.getInTime(u));
                result.add((int) currentDistance);
            }
        }

        return result.stream().mapToInt(i -> i).toArray();
    }
}
