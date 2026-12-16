package leetcode.trees.lc_3559_number_of_ways_to_assign_edge_weights_ii.java;

// Problem: Number of Ways to Assign Edge Weights II
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-ii/

import java.util.*;

class LCA {

    private int n;
    private int m;
    private int[] d;
    private List<Integer>[] e;
    private int[][] f;

    public LCA(int[][] edges, int root) {
        n = edges.length + 1;
        m = (int) (Math.log(n) / Math.log(2)) + 1;
        e = new ArrayList[n + 1];
        d = new int[n + 1];
        f = new int[n + 1][m];

        for (int i = 0; i <= n; i++) {
            e[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            e[u].add(v);
            e[v].add(u);
        }

        dfs(root, 0);

        for (int i = 1; i < m; i++) {
            for (int x = 1; x <= n; x++) {
                f[x][i] = f[f[x][i - 1]][i - 1];
            }
        }
    }

    private void dfs(int x, int fa) {
        f[x][0] = fa;
        for (int y : e[x]) {
            if (y == fa) {
                continue;
            }
            d[y] = d[x] + 1;
            dfs(y, x);
        }
    }

    public int lca(int x, int y) {
        if (d[x] > d[y]) {
            int temp = x;
            x = y;
            y = temp;
        }

        for (int i = m - 1; i >= 0; i--) {
            if (d[x] <= d[f[y][i]]) {
                y = f[y][i];
            }
        }

        if (x == y) {
            return x;
        }

        for (int i = m - 1; i >= 0; i--) {
            if (f[y][i] != f[x][i]) {
                x = f[x][i];
                y = f[y][i];
            }
        }

        return f[x][0];
    }

    public int dis(int x, int y) {
        return d[x] + d[y] - d[lca(x, y)] * 2;
    }
}

/**
 * [PROBLEM STATEMENT]
 * #3559 - Number of Ways to Assign Edge Weights II (Hard)
 *
 * There is an undirected tree with n nodes labeled from 1 to n, rooted at node 1. The tree is represented
 * by a 2D integer array edges of length n - 1, where edges[i] = [u_i, v_i] indicates that there is an edge
 * between nodes u_i and v_i.
 *
 * Initially, all edges have a weight of 0. You must assign each edge a weight of either 1 or 2.
 *
 * The cost of a path between any two nodes u and v is the total weight of all edges in the path connecting them.
 *
 * You are given a 2D integer array queries. For each queries[i] = [u_i, v_i], determine the number of ways
 * to assign weights to edges in the path such that the cost of the path between u_i and v_i is odd.
 *
 * Return an array answer, where answer[i] is the number of valid assignments for queries[i].
 *
 * Since the answer may be large, apply modulo 10^9 + 7 to each answer[i].
 *
 * Note: For each query, disregard all edges not in the path between node u_i and v_i.
 *
 * Example 1:
 *
 * Input: edges = [[1,2]], queries = [[1,1],[1,2]]
 *
 * Output: [0,1]
 *
 * Explanation:
 *
 * - Query [1,1]: The path from Node 1 to itself consists of no edges, so the cost is 0. Thus, the number of
 * valid assignments is 0.
 *
 * - Query [1,2]: The path from Node 1 to Node 2 consists of one edge (1 -> 2). Assigning weight 1 makes the
 * cost odd, while 2 makes it even. Thus, the number of valid assignments is 1.
 *
 * Example 2:
 *
 * Input: edges = [[1,2],[1,3],[3,4],[3,5]], queries = [[1,4],[3,4],[2,5]]
 *
 * Output: [2,1,4]
 *
 * Explanation:
 *
 * - Query [1,4]: The path from Node 1 to Node 4 consists of two edges (1 -> 3 and 3 -> 4). Assigning
 * weights (1,2) or (2,1) results in an odd cost. Thus, the number of valid assignments is 2.
 *
 * - Query [3,4]: The path from Node 3 to Node 4 consists of one edge (3 -> 4). Assigning weight 1 makes the
 * cost odd, while 2 makes it even. Thus, the number of valid assignments is 1.
 *
 * - Query [2,5]: The path from Node 2 to Node 5 consists of three edges (2 -> 1, 1 -> 3, and 3 -> 5).
 * Assigning (1,2,2), (2,1,2), (2,2,1), or (1,1,1) makes the cost odd. Thus, the number of valid assignments
 * is 4.
 *
 * Constraints:
 *
 * - 2 <= n <= 10^5
 *
 * - edges.length == n - 1
 *
 * - edges[i] == [u_i, v_i]
 *
 * - 1 <= queries.length <= 10^5
 *
 * - queries[i] == [u_i, v_i]
 *
 * - 1 <= u_i, v_i <= n
 *
 * - edges represents a valid tree.
 */
public class Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach1 {

    private static final int MOD = 1000000007;
    private static final int N = 100010;
    private static int[] p2 = new int[N];

    static {
        p2[0] = 1;
        for (int i = 1; i < N; i++) {
            p2[i] = (int) (((long) p2[i - 1] * 2) % MOD);
        }
    }

    public int[] assignEdgeWeights(int[][] edges, int[][] queries) {
        LCA lca = new LCA(edges, 1);
        int m = queries.length;
        int[] res = new int[m];

        for (int i = 0; i < m; i++) {
            int x = queries[i][0];
            int y = queries[i][1];
            if (x != y) {
                res[i] = p2[lca.dis(x, y) - 1];
            }
        }

        return res;
    }
}
