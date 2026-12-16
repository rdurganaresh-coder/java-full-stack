package leetcode.trees.lc_3380_maximum_area_rectangle_with_point_constraints_i.java;

// Problem: Maximum Area Rectangle With Point Constraints I
// Approach 1/1: O(n^2) Approach using TreeMap and Hashmap
// Source: https://leetcode.com/problems/maximum-area-rectangle-with-point-constraints-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3380 - Maximum Area Rectangle With Point Constraints I (Medium)
 *
 * You are given an array points where points[i] = [x_i, y_i] represents the coordinates of a point on an
 * infinite plane.
 *
 * Your task is to find the maximum area of a rectangle that:
 *
 * - Can be formed using four of these points as its corners.
 *
 * - Does not contain any other point inside or on its border.
 *
 * - Has its edges parallel to the axes.
 *
 * Return the maximum area that you can obtain or -1 if no such rectangle is possible.
 *
 * Example 1:
 *
 * Input: points = [[1,1],[1,3],[3,1],[3,3]]
 *
 * Output: 4
 *
 * Explanation:
 *
 * We can make a rectangle with these 4 points as corners and there is no other point that lies inside or on
 * the border. Hence, the maximum possible area would be 4.
 *
 * Example 2:
 *
 * Input: points = [[1,1],[1,3],[3,1],[3,3],[2,2]]
 *
 * Output: -1
 *
 * Explanation:
 *
 * There is only one rectangle possible is with points [1,1], [1,3], [3,1] and [3,3] but [2,2] will always
 * lie inside it. Hence, returning -1.
 *
 * Example 3:
 *
 * Input: points = [[1,1],[1,3],[3,1],[3,3],[1,2],[3,2]]
 *
 * Output: 2
 *
 * Explanation:
 *
 * The maximum area rectangle is formed by the points [1,3], [1,2], [3,2], [3,3], which has an area of 2.
 * Additionally, the points [1,1], [1,2], [3,1], [3,2] also form a valid rectangle with the same area.
 *
 * Constraints:
 *
 * - 1 <= points.length <= 10
 *
 * - points[i].length == 2
 *
 * - 0 <= x_i, y_i <= 100
 *
 * - All the given points are unique.
 */
public class Solution3380_MaximumAreaRectangleWithPointConstraintsI {
    public int maxRectangleArea(int[][] points) {
        TreeMap<Integer, TreeSet<Integer>> xMap = new TreeMap<>();
        HashMap<Integer, TreeSet<Integer>> yMap = new HashMap<>();

        for (int[] point : points) {
            xMap.computeIfAbsent(point[0], k -> new TreeSet<>()).add(point[1]);
            yMap.computeIfAbsent(point[1], k -> new TreeSet<>()).add(point[0]);
        }

        // Traverse through all the vertical edges and try to form a valid rectangle.
        int maxArea = -1;
        for (Map.Entry<Integer, TreeSet<Integer>> x : xMap.entrySet()) {
            // Found a vertical left edge.
            if (x.getValue().size() > 1) {
                int leftEdgeX = x.getKey();
                List<Integer> y = x.getValue().stream().toList();
                // Iterate through all the vertical left edges of a rectangle for same x.
                for (int i = 1; i < y.size(); i++) {
                    Integer rightEdgeX = yMap.get(y.get(i)).higher(leftEdgeX);
                    // Check for valid rectangle.
                    if (rightEdgeX == null
                            || !rightEdgeX.equals(yMap.get(y.get(i - 1)).higher(leftEdgeX))
                            || !isValidRectangle(xMap, leftEdgeX, rightEdgeX, y.get(i - 1), y.get(i))) {
                        continue;
                    }
                    maxArea = Math.max(
                            maxArea, (rightEdgeX - leftEdgeX) * (y.get(i) - y.get(i - 1)));
                }
            }
        }
        return maxArea;
    }

    private boolean isValidRectangle(TreeMap<Integer, TreeSet<Integer>> sortedPointsX, int x1, int x2, int y1, int y2) {
        Map<Integer, TreeSet<Integer>> betweenX = sortedPointsX.subMap(x1, true, x2, true);
        int count = 0;
        for (TreeSet<Integer> ySet : betweenX.values()) {
            // Count the number of points that fall on rectangle.
            for (Integer y : ySet) {
                if (y >= y1 && y <= y2) {
                    count++;
                }
            }
        }
        // There should always be 4 right corner points given the constraints for valid
        // rectangle.
        return count == 4;
    }
}
