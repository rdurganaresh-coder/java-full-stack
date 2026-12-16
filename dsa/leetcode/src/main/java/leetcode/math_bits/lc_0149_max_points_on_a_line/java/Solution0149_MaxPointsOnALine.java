package leetcode.math_bits.lc_0149_max_points_on_a_line.java;

// Problem: Max Points on a Line
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/max-points-on-a-line/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #149 - Max Points on a Line (Hard)
 *
 * Given an array of points where points[i] = [x_i, y_i] represents a point on the X-Y plane, return the
 * maximum number of points that lie on the same straight line.
 *
 * Example 1:
 *
 * Input: points = [[1,1],[2,2],[3,3]]
 * Output: 3
 *
 * Example 2:
 *
 * Input: points = [[1,1],[3,2],[5,3],[4,1],[2,3],[1,4]]
 * Output: 4
 *
 * Constraints:
 *
 * - 1 <= points.length <= 300
 *
 * - points[i].length == 2
 *
 * - -10^4 <= x_i, y_i <= 10^4
 *
 * - All the points are unique.
 */
public class Solution0149_MaxPointsOnALine {
    public int maxPoints(int[][] points) {
        int res = 1;
        for (int i = 0; i < points.length; i++) {
            int[] p1 = points[i];
            Map<Double, Integer> counter = new HashMap<>();
            for (int j = i + 1; j < points.length; j++) {
                int[] p2 = points[j];
                double slope;
                if (p1[0] == p2[0]) {
                    slope = Double.MAX_VALUE;
                } else if (p1[1] == p2[1]) {
                    slope = 0;
                } else {
                    slope = (double) (p2[1] - p1[1]) / (double) (p2[0] - p1[0]);
                }
                counter.put(slope, counter.getOrDefault(slope, 0) + 1);
                res = Math.max(res, counter.get(slope) + 1);
            }
        }
        return res;
    }
}
