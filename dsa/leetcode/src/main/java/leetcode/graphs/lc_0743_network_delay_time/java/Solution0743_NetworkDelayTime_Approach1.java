package leetcode.graphs.lc_0743_network_delay_time.java;

// Problem: Network Delay Time
// Approach 1/3: [Super Easy🔥] | Bellman-Ford Optimization Summary🚀 | Java, C++, Python, JavaScript
// Source: https://leetcode.com/problems/network-delay-time/

import java.util.*;

import java.util.Arrays;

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
public class Solution0743_NetworkDelayTime_Approach1 {
    public int networkDelayTime(int[][] times, int n, int k) {
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        // Relax edges N-1 times
        for (int i = 1; i < n; i++) {
            for (int[] edge : times) {
                int u = edge[0], v = edge[1], w = edge[2];
                if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                }
            }
        }

        int result = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) return -1;
            result = Math.max(result, dist[i]);
        }
        return result;
    }
}
