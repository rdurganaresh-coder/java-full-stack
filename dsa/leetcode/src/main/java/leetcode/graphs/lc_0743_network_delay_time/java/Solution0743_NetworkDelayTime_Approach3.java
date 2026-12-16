package leetcode.graphs.lc_0743_network_delay_time.java;

// Problem: Network Delay Time
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/network-delay-time/

import java.util.*;

// Bellman Ford ALgorithm
// Time Complexty (n * t) | Space Complexity O(n) where t is the length of times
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
public class Solution0743_NetworkDelayTime_Approach3 {

    public int networkDelayTime(int[][] times, int n, int k) {
        // initialize an array with max value of size n
        int[] paths = new int[n];
        Arrays.fill(paths, Integer.MAX_VALUE);

        paths[k - 1] = 0;

        for (int i = 0; i < n; i++) {
            // make a copy of paths
            int[] temp = new int[n];
            temp = Arrays.copyOf(paths, paths.length);

            // loop through times
            for (int j = 0; j < times.length; j++) {
                int src = times[j][0]; // source
                int tgt = times[j][1]; // target
                int time = times[j][2]; // time

                if (
                    temp[src - 1] != Integer.MAX_VALUE &&
                    temp[src - 1] + time < temp[tgt - 1]
                ) {
                    temp[tgt - 1] = temp[src - 1] + time;
                }
            }

            // set paths to temp
            paths = temp;
        }

        int result = Integer.MIN_VALUE;

        // calculate max value
        for (int i = 0; i < n; i++) {
            if (paths[i] == Integer.MAX_VALUE) {
                return -1;
            }
            result = Math.max(result, paths[i]);
        }

        // return result
        return result;
    }
}
