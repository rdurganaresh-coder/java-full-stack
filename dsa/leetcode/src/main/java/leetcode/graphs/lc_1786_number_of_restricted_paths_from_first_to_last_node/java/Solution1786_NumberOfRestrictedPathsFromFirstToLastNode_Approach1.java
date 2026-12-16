package leetcode.graphs.lc_1786_number_of_restricted_paths_from_first_to_last_node.java;

// Problem: Number of Restricted Paths From First to Last Node
// Approach 1/3: Java solution || DFS approach
// Source: https://leetcode.com/problems/number-of-restricted-paths-from-first-to-last-node/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1786 - Number of Restricted Paths From First to Last Node (Medium)
 *
 * There is an undirected weighted connected graph. You are given a positive integer n which denotes that
 * the graph has n nodes labeled from 1 to n, and an array edges where each edges[i] = [u_i, v_i, weight_i]
 * denotes that there is an edge between nodes u_i and v_i with weight equal to weight_i.
 *
 * A path from node start to node end is a sequence of nodes [z_0, z_1,_ z_2, ..., z_k] such that z_0 =
 * start and z_k = end and there is an edge between z_i and z_i+1 where 0 <= i <= k-1.
 *
 * The distance of a path is the sum of the weights on the edges of the path. Let distanceToLastNode(x)
 * denote the shortest distance of a path between node n and node x. A restricted path is a path that also
 * satisfies that distanceToLastNode(z_i) > distanceToLastNode(z_i+1) where 0 <= i <= k-1.
 *
 * Return the number of restricted paths from node 1 to node n. Since that number may be too large, return
 * it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: n = 5, edges = [[1,2,3],[1,3,3],[2,3,1],[1,4,2],[5,2,2],[3,5,1],[5,4,10]]
 * Output: 3
 * Explanation: Each circle contains the node number in black and its distanceToLastNode value in blue. The
 * three restricted paths are:
 * 1) 1 --> 2 --> 5
 * 2) 1 --> 2 --> 3 --> 5
 * 3) 1 --> 3 --> 5
 *
 * Example 2:
 *
 * Input: n = 7, edges = [[1,3,1],[4,1,2],[7,3,4],[2,5,3],[5,6,1],[6,7,2],[7,5,3],[2,6,4]]
 * Output: 1
 * Explanation: Each circle contains the node number in black and its distanceToLastNode value in blue. The
 * only restricted path is 1 --> 3 --> 7.
 *
 * Constraints:
 *
 * - 1 <= n <= 2 * 10^4
 *
 * - n - 1 <= edges.length <= 4 * 10^4
 *
 * - edges[i].length == 3
 *
 * - 1 <= u_i, v_i <= n
 *
 * - u_i != v_i
 *
 * - 1 <= weight_i <= 10^5
 *
 * - There is at most one edge between any two nodes.
 *
 * - There is at least one path between any two nodes.
 */
public class Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach1 {
    int mod = 1000000007;

    public class Pair {
        int vtx;
        long cost;

        public Pair(int vtx, long cost) {
            this.vtx = vtx;
            this.cost = cost;
        }
    }

    public int countRestrictedPaths(int n, int[][] edges) {
        HashMap<Integer, HashMap<Integer, Integer>> map = new HashMap<>();
        for (int i = 1; i <= n; i++) {
            map.put(i, new HashMap<>());
        }
        for (int[] arr : edges) {
            int a = arr[0];
            int b = arr[1];
            int cost = arr[2];
            map.get(a).put(b, cost);
            map.get(b).put(a, cost);
        }

        long[] dis = new long[n + 1];
        Arrays.fill(dis, Long.MAX_VALUE);
        dijkstra(map, dis);
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
        return dfs(1, n, dp, map, dis);
    }

    public void dijkstra(HashMap<Integer, HashMap<Integer, Integer>> map, long[] dis) {
        PriorityQueue<Pair> pq = new PriorityQueue<>(new Comparator<Pair>() {
            @Override
            public int compare(Pair o1, Pair o2) {
                return Long.compare(o1.cost, o2.cost);
            }
        });
        int n = dis.length - 1;
        dis[n] = 0;
        pq.add(new Pair(n, 0));
        while (!pq.isEmpty()) {
            Pair rv = pq.poll();
            int vtx = rv.vtx;
            long cost = rv.cost;
            if (cost > dis[vtx]) continue;

            for (int nbrs : map.get(vtx).keySet()) {
                long c = map.get(vtx).get(nbrs) + cost;
                if (c < dis[nbrs]) {
                    dis[nbrs] = c;
                    pq.add(new Pair(nbrs, c));
                }
            }
        }
    }

    public int dfs(int node, int n, int[] dp, HashMap<Integer, HashMap<Integer, Integer>> map, long[] dis) {
        if (node == n) {
            return 1;
        }
        if (dp[node] != -1) {
            return dp[node];
        }

        long a = 0;
        for (int nbrs : map.get(node).keySet()) {

            if (dis[node] > dis[nbrs]) {
                a = (a + dfs(nbrs, n, dp, map, dis)) % mod;
            }
        }
        return dp[node] = (int) (a % mod);
    }
}
