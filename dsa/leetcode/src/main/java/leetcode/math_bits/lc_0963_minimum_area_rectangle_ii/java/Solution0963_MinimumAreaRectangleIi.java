package leetcode.math_bits.lc_0963_minimum_area_rectangle_ii.java;

// Problem: Minimum Area Rectangle II
// Approach 1/1: Minimum Area Rectangle II
// Source: https://leetcode.com/problems/minimum-area-rectangle-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #963 - Minimum Area Rectangle II (Medium)
 *
 * You are given an array of points in the X-Y plane points where points[i] = [x_i, y_i].
 *
 * Return the minimum area of any rectangle formed from these points, with sides not necessarily parallel to
 * the X and Y axes. If there is not any such rectangle, return 0.
 *
 * Answers within 10^-5 of the actual answer will be accepted.
 *
 * Example 1:
 *
 * Input: points = [[1,2],[2,1],[1,0],[0,1]]
 * Output: 2.00000
 * Explanation: The minimum area rectangle occurs at [1,2],[2,1],[1,0],[0,1], with an area of 2.
 *
 * Example 2:
 *
 * Input: points = [[0,1],[2,1],[1,1],[1,0],[2,0]]
 * Output: 1.00000
 * Explanation: The minimum area rectangle occurs at [1,0],[1,1],[2,1],[2,0], with an area of 1.
 *
 * Example 3:
 *
 * Input: points = [[0,3],[1,2],[3,1],[1,3],[2,1]]
 * Output: 0
 * Explanation: There is no possible rectangle to form from these points.
 *
 * Constraints:
 *
 * - 1 <= points.length <= 50
 *
 * - points[i].length == 2
 *
 * - 0 <= x_i, y_i <= 4 * 10^4
 *
 * - All the given points are unique.
 */
public class Solution0963_MinimumAreaRectangleIi {
    public double minAreaFreeRect(int[][] points) {
        int n = points.length;
        Map<String, List<int[]>> map = new HashMap<>();
        double minArea = Double.MAX_VALUE;

        // Step 1: Generate all point pairs and group them by same midpoint and diagonal length
        for (int i = 0; i < n; ++i) {
            for (int j = i + 1; j < n; ++j) {
                int x1 = points[i][0], y1 = points[i][1];
                int x2 = points[j][0], y2 = points[j][1];

                int centerX = x1 + x2;
                int centerY = y1 + y2;
                int distSq = (x1 - x2)*(x1 - x2) + (y1 - y2)*(y1 - y2);

                String key = centerX + "," + centerY + "," + distSq;
                map.computeIfAbsent(key, k -> new ArrayList<>()).add(new int[]{i, j});
            }
        }

        // Step 2: For each group with same midpoint and distance, check if they can form a rectangle
        for (List<int[]> group : map.values()) {
            int size = group.size();
            for (int i = 0; i < size; ++i) {
                for (int j = i + 1; j < size; ++j) {
                    int[] pair1 = group.get(i);
                    int[] pair2 = group.get(j);

                    int[] A = points[pair1[0]];
                    int[] B = points[pair1[1]];
                    int[] C = points[pair2[0]];

                    double side1 = distance(A, C);
                    double side2 = distance(B, C);

                    double area = side1 * side2;
                    if (area < minArea && area != 0) {
                        minArea = area;
                    }
                }
            }
        }

        return minArea == Double.MAX_VALUE ? 0 : minArea;
    }

    private double distance(int[] a, int[] b) {
        int dx = a[0] - b[0];
        int dy = a[1] - b[1];
        return Math.sqrt(dx * dx + dy * dy);
    }
}
