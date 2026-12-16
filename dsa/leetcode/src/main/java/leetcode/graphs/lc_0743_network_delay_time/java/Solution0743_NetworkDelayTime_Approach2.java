package leetcode.graphs.lc_0743_network_delay_time.java;

// Problem: Network Delay Time
// Approach 2/3: Clean Dijkstra Solution | C++ | Java | Python
// Source: https://leetcode.com/problems/network-delay-time/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #743 - Network Delay Time (Medium)
 *
 * You are given a network of n nodes, labeled from 1 to n. You are also given times, a list of travel times
 * as directed edges times[i] = (u_i, v_i, w_i), where u_i is the source node, v_i is the target node, and
 * w_i is the time it takes for a signal to travel from source to target.
 *
 * We will send a signal from a given node k. Return the minimum time it takes for all the n nodes to
 * receive the signal. If it is impossible for all the n nodes to receive the signal, return -1.
 *
 * Example 1:
 *
 * Input: times = [[2,1,1],[2,3,1],[3,4,1]], n = 4, k = 2
 * Output: 2
 *
 * Example 2:
 *
 * Input: times = [[1,2,1]], n = 2, k = 1
 * Output: 1
 *
 * Example 3:
 *
 * Input: times = [[1,2,1]], n = 2, k = 2
 * Output: -1
 *
 * Constraints:
 *
 * - 1 <= k <= n <= 100
 *
 * - 1 <= times.length <= 6000
 *
 * - times[i].length == 3
 *
 * - 1 <= u_i, v_i <= n
 *
 * - u_i != v_i
 *
 * - 0 <= w_i <= 100
 *
 * - All the pairs (u_i, v_i) are unique. (i.e., no multiple edges.)
 */
public class Solution0743_NetworkDelayTime_Approach2 {
    public int networkDelayTime(int[][] times, int n, int k) {

        List<List<int[]>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : times) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            adj.get(u).add(new int[]{v, w});
        }

        PriorityQueue<int[]> pq =
                new PriorityQueue<>((a, b) -> a[0] - b[0]);

        int[] dist = new int[n + 1];
        Arrays.fill(dist, (int)1e9);

        dist[k] = 0;
        pq.offer(new int[]{0, k});

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();
            int dis = curr[0];
            int node = curr[1];

            if (dis > dist[node]) continue;

            for (int[] it : adj.get(node)) {

                int adjNode = it[0];
                int wt = it[1];

                if (dis + wt < dist[adjNode]) {

                    dist[adjNode] = dis + wt;
                    pq.offer(new int[]{dist[adjNode], adjNode});
                }
            }
        }

        int ans = 0;

        for (int i = 1; i <= n; i++) {
            if (dist[i] == (int)1e9) return -1;
            ans = Math.max(ans, dist[i]);
        }

        return ans;
    }
}
