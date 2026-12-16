package leetcode.arrays.lc_2492_minimum_score_of_a_path_between_two_cities.java;

// Problem: Minimum Score of a Path Between Two Cities
// Approach 2/2: Bfs on the connected component | video solution available
// Source: https://leetcode.com/problems/minimum-score-of-a-path-between-two-cities/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2492 - Minimum Score of a Path Between Two Cities (Medium)
 *
 * You are given a positive integer n representing n cities numbered from 1 to n. You are also given a 2D
 * array roads where roads[i] = [a_i, b_i, distance_i] indicates that there is a bidirectional road between
 * cities a_i and b_i with a distance equal to distance_i. The cities graph is not necessarily connected.
 *
 * The score of a path between two cities is defined as the minimum distance of a road in this path.
 *
 * Return the minimum possible score of a path between cities 1 and n.
 *
 * Note:
 *
 * - A path is a sequence of roads between two cities.
 *
 * - It is allowed for a path to contain the same road multiple times, and you can visit cities 1 and n
 * multiple times along the path.
 *
 * - The test cases are generated such that there is at least one path between 1 and n.
 *
 * Example 1:
 *
 * Input: n = 4, roads = [[1,2,9],[2,3,6],[2,4,5],[1,4,7]]
 * Output: 5
 * Explanation: The path from city 1 to 4 with the minimum score is: 1 -> 2 -> 4. The score of this path is
 * min(9,5) = 5.
 * It can be shown that no other path has less score.
 *
 * Example 2:
 *
 * Input: n = 4, roads = [[1,2,2],[1,3,4],[3,4,7]]
 * Output: 2
 * Explanation: The path from city 1 to 4 with the minimum score is: 1 -> 2 -> 1 -> 3 -> 4. The score of
 * this path is min(2,2,4,7) = 2.
 *
 * Constraints:
 *
 * - 2 <= n <= 10^5
 *
 * - 1 <= roads.length <= 10^5
 *
 * - roads[i].length == 3
 *
 * - 1 <= a_i, b_i <= n
 *
 * - a_i != b_i
 *
 * - 1 <= distance_i <= 10^4
 *
 * - There are no repeated edges.
 *
 * - There is at least one path between 1 and n.
 */
public class Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach2 {
    public int minScore(int n, int[][] roads) {

        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] road : roads) {
            int u = road[0];
            int v = road[1];
            int w = road[2];

            adj.get(u).add(new int[]{v, w});
            adj.get(v).add(new int[]{u, w});
        }

        boolean[] vis = new boolean[n + 1];
        Queue<Integer> q = new LinkedList<>();

        q.offer(1);
        vis[1] = true;

        int ans = Integer.MAX_VALUE;

        while (!q.isEmpty()) {

            int node = q.poll();

            for (int[] edge : adj.get(node)) {
                int nei = edge[0];
                int wt = edge[1];

                ans = Math.min(ans, wt);

                if (!vis[nei]) {
                    vis[nei] = true;
                    q.offer(nei);
                }
            }
        }

        return ans;
    }
}
