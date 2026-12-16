package leetcode.graphs.lc_1786_number_of_restricted_paths_from_first_to_last_node.java;

// Problem: Number of Restricted Paths From First to Last Node
// Approach 3/3: dijkstra + dp 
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
public class Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach3 {
    public int countRestrictedPaths(int n, int[][] edges) {
        int mod = 1000000007;
        List<int[]>[] paths = new ArrayList[n + 1];
        for(int i = 0; i <= n; i++){
            paths[i] = new ArrayList<>();
        }
        for(int[] x: edges){
            int u = x[0], v = x[1], w = x[2];
            paths[u].add(new int[]{v, w});
            paths[v].add(new int[]{u, w});
        }

        int[] weight = new int[n + 1];
        Arrays.fill(weight, Integer.MAX_VALUE);
        weight[n] = 0;

        Queue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.add(new int[]{n, 0});

        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int u = curr[0], w = curr[1];

            if(w > weight[u]) continue;

            for(int[] x: paths[u]){
                int v = x[0], t = x[1];
                if(weight[v] > t + w){
                    weight[v] = t + w;
                    pq.add(new int[]{v, weight[v]});
                }
            }
        }

        int[] dp = new int[n + 1];
        dp[n] = 1;
        pq.add(new int[]{n, 0});
        boolean[] visited = new boolean[n + 1];
        visited[n] = true;

        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int u = curr[0], w = curr[1];

            for(int[] x: paths[u]){
                int v = x[0];
                if(weight[v] > weight[u]){
                    dp[v] = (dp[v] + dp[u]) % mod;
                    if(!visited[v]){
                        pq.add(new int[]{v, weight[v]});
                        visited[v] = true;
                    }
                }
            }
        }

        return dp[1];
    }
}
