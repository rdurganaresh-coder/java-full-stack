package leetcode.graphs.lc_1976_number_of_ways_to_arrive_at_destination.java;

// Problem: Number of Ways to Arrive at Destination
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/number-of-ways-to-arrive-at-destination/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1976 - Number of Ways to Arrive at Destination (Medium)
 *
 * You are in a city that consists of n intersections numbered from 0 to n - 1 with bi-directional roads
 * between some intersections. The inputs are generated such that you can reach any intersection from any
 * other intersection and that there is at most one road between any two intersections.
 *
 * You are given an integer n and a 2D integer array roads where roads[i] = [u_i, v_i, time_i] means that
 * there is a road between intersections u_i and v_i that takes time_i minutes to travel. You want to know
 * in how many ways you can travel from intersection 0 to intersection n - 1 in the shortest amount of time.
 *
 * Return the number of ways you can arrive at your destination in the shortest amount of time. Since the
 * answer may be large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: n = 7, roads = [[0,6,7],[0,1,2],[1,2,3],[1,3,3],[6,3,3],[3,5,1],[6,5,1],[2,5,1],[0,4,5],[4,6,2]]
 * Output: 4
 * Explanation: The shortest amount of time it takes to go from intersection 0 to intersection 6 is 7 minutes.
 * The four ways to get there in 7 minutes are:
 * - 0  6
 * - 0  4  6
 * - 0  1  2  5  6
 * - 0  1  3  5  6
 *
 * Example 2:
 *
 * Input: n = 2, roads = [[1,0,10]]
 * Output: 1
 * Explanation: There is only one way to go from intersection 0 to intersection 1, and it takes 10 minutes.
 *
 * Constraints:
 *
 * - 1 <= n <= 200
 *
 * - n - 1 <= roads.length <= n * (n - 1) / 2
 *
 * - roads[i].length == 3
 *
 * - 0 <= u_i, v_i <= n - 1
 *
 * - 1 <= time_i <= 10^9
 *
 * - u_i != v_i
 *
 * - There is at most one road connecting any two intersections.
 *
 * - You can reach any intersection from any other intersection.
 */
public class Solution1976_NumberOfWaysToArriveAtDestination_Approach2 {

    private static final int MOD = 1_000_000_007;

    public int countPaths(int n, int[][] roads) {
        long[][][] dp = new long[n][n][2];

        // dp[src][dest][0] stores the minimum time between src and dest
        // dp[src][dest][1] stores the number of ways to reach dest from src
        // with the minimum time

        // Initialize the dp table
        for (int src = 0; src < n; src++) {
            for (int dest = 0; dest < n; dest++) {
                if (src != dest) {
                    // Set a large initial time
                    dp[src][dest][0] = (long) 1e12;
                    // No paths yet
                    dp[src][dest][1] = 0;
                } else {
                    // Distance from a node to itself is 0
                    dp[src][dest][0] = 0;
                    // Only one trivial way (staying at the node)
                    dp[src][dest][1] = 1;
                }
            }
        }

        // Initialize direct roads from the input
        for (int[] road : roads) {
            int startNode = road[0], endNode = road[1], travelTime = road[2];
            dp[startNode][endNode][0] = travelTime;
            dp[endNode][startNode][0] = travelTime;
            // There is one direct path
            dp[startNode][endNode][1] = 1;
            // Since the roads are bidirectional
            dp[endNode][startNode][1] = 1;
        }

        // Apply the Floyd-Warshall algorithm to compute shortest paths
        // Intermediate node
        for (int mid = 0; mid < n; mid++) {
            // Starting node
            for (int src = 0; src < n; src++) {
                // Destination node
                for (int dest = 0; dest < n; dest++) {
                    // Avoid self-loops
                    if (src != mid && dest != mid) {
                        long newTime = dp[src][mid][0] + dp[mid][dest][0];

                        if (newTime < dp[src][dest][0]) {
                            // Found a shorter path
                            dp[src][dest][0] = newTime;
                            dp[src][dest][1] =
                                (dp[src][mid][1] * dp[mid][dest][1]) % MOD;
                        } else if (newTime == dp[src][dest][0]) {
                            // Another way to achieve the same shortest time
                            dp[src][dest][1] =
                                (dp[src][dest][1] +
                                    dp[src][mid][1] * dp[mid][dest][1]) %
                                MOD;
                        }
                    }
                }
            }
        }

        // Return the number of shortest paths from node (n-1) to node 0
        return (int) dp[n - 1][0][1];
    }
}
