package leetcode.trees.lc_3515_shortest_path_in_a_weighted_tree.java;

// Problem: Shortest Path in a Weighted Tree
// Approach 1/3: FenTree + DFS - Deatailed Explanation - Python/Java/C++
// Source: https://leetcode.com/problems/shortest-path-in-a-weighted-tree/

import java.util.*;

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
public class Solution3515_ShortestPathInAWeightedTree_Approach1 {
    static class FenTree {
        int[] tree;
        int n;

        FenTree(int n) {
            this.n = n;
            tree = new int[n + 2];
        }

        void update(int i, int d) {
            while (i <= n) {
                tree[i] += d;
                i += i & -i;
            }
        }

        int query(int i) {
            int sum = 0;
            while (i > 0) {
                sum += tree[i];
                i -= i & -i;
            }
            return sum;
        }

        void rangeUpdate(int l, int r, int d) {
            update(l, d);
            update(r + 1, -d);
        }
    }

    public int[] treeQueries(int n, int[][] edges, int[][] queries) {
        Map<Integer, List<int[]>> adj = new HashMap<>();
        for (int i = 1; i <= n; i++) adj.put(i, new ArrayList<>());

        for (int[] e : edges) {
            int u = e[0], v = e[1], w = e[2];
            adj.get(u).add(new int[]{v, w});
            adj.get(v).add(new int[]{u, w});
        }

        int[] t_in = new int[n + 1];
        int[] t_out = new int[n + 1];
        int[] dist = new int[n + 1];
        int[] time = {1};
        Map<String, Integer> mp = new HashMap<>();

        dfs(1, 0, 0, adj, t_in, t_out, dist, time, mp);

        FenTree tree = new FenTree(n);
        List<Integer> ansList = new ArrayList<>();

        for (int[] q : queries) {
            if (q[0] == 1) {
                int u = q[1], v = q[2], newW = q[3];
                int parent = (t_in[u] < t_in[v]) ? u : v;
                int child = (t_in[u] < t_in[v]) ? v : u;

                String key = parent + "," + child;
                int oldW = mp.get(key);
                int d = newW - oldW;

                tree.rangeUpdate(t_in[child], t_out[child], d);
                mp.put(key, newW);
            } else {
                int x = q[1];
                int total = dist[x] + tree.query(t_in[x]);
                ansList.add(total);
            }
        }

        int[] ans = new int[ansList.size()];
        for (int i = 0; i < ansList.size(); i++) {
            ans[i] = ansList.get(i);
        }

        return ans;
    }

    private void dfs(int u, int parent, int d, Map<Integer, List<int[]>> adj,
                     int[] t_in, int[] t_out, int[] dist, int[] time,
                     Map<String, Integer> mp) {
        dist[u] = d;
        t_in[u] = time[0]++;

        for (int[] nei : adj.get(u)) {
            int v = nei[0], w = nei[1];
            if (v != parent) {
                mp.put(u + "," + v, w);
                dfs(v, u, d + w, adj, t_in, t_out, dist, time, mp);
            }
        }
        t_out[u] = time[0] - 1;
    }
}
