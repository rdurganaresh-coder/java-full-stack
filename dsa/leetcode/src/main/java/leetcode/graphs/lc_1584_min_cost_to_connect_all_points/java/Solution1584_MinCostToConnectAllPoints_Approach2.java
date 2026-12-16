package leetcode.graphs.lc_1584_min_cost_to_connect_all_points.java;

// Problem: Min Cost to Connect All Points
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/min-cost-to-connect-all-points/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1584 - Min Cost to Connect All Points (Medium)
 *
 * You are given an array points representing integer coordinates of some points on a 2D-plane, where
 * points[i] = [x_i, y_i].
 *
 * The cost of connecting two points [x_i, y_i] and [x_j, y_j] is the manhattan distance between them: |x_i
 * - x_j| + |y_i - y_j|, where |val| denotes the absolute value of val.
 *
 * Return the minimum cost to make all points connected. All points are connected if there is exactly one
 * simple path between any two points.
 *
 * Example 1:
 *
 * Input: points = [[0,0],[2,2],[3,10],[5,2],[7,0]]
 * Output: 20
 * Explanation:
 *
 * We can connect the points as shown above to get the minimum cost of 20.
 * Notice that there is a unique path between every pair of points.
 *
 * Example 2:
 *
 * Input: points = [[3,12],[-2,5],[-4,1]]
 * Output: 18
 *
 * Constraints:
 *
 * - 1 <= points.length <= 1000
 *
 * - -10^6 <= x_i, y_i <= 10^6
 *
 * - All pairs (x_i, y_i) are distinct.
 */
public class Solution1584_MinCostToConnectAllPoints_Approach2 {

    // Time Complexity: O(N^2 log(N)) where N is the length of points. N^2 comes from the fact we need to find the distance between a currNode and every other node to pick the shortest distance. log(N) comes from Priority Queue
    // Space Complexity: O(N^2)
    public int minCostConnectPoints(int[][] points) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]); // edge weight, the index of next node
        pq.offer(new int[] { 0, 0 });
        int len = points.length;
        Set<Integer> visited = new HashSet<>();
        int cost = 0;

        // When visited.size() == points.len meaning that all the nodes has been connected.
        while (visited.size() < len) {
            int[] arr = pq.poll();

            int weight = arr[0];
            int currNode = arr[1];

            if (visited.contains(currNode)) continue;

            visited.add(currNode);
            cost += weight;

            for (int nextNode = 0; nextNode < len; nextNode++) {
                if (!visited.contains(nextNode)) {
                    int nextWeight =
                        Math.abs(points[nextNode][0] - points[currNode][0]) +
                        Math.abs(points[nextNode][1] - points[currNode][1]);
                    pq.offer(new int[] { nextWeight, nextNode });
                }
            }
        }

        return cost;
    }
}
