package leetcode.math_bits.lc_2249_count_lattice_points_inside_a_circle.java;

// Problem: Count Lattice Points Inside a Circle
// Approach 3/3: Solution with INDIAN TAdka || [cpp - java - py] code 
// Source: https://leetcode.com/problems/count-lattice-points-inside-a-circle/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2249 - Count Lattice Points Inside a Circle (Medium)
 *
 * Given a 2D integer array circles where circles[i] = [x_i, y_i, r_i] represents the center (x_i, y_i) and
 * radius r_i of the i^th circle drawn on a grid, return the number of lattice points that are present
 * inside at least one circle.
 *
 * Note:
 *
 * - A lattice point is a point with integer coordinates.
 *
 * - Points that lie on the circumference of a circle are also considered to be inside it.
 *
 * Example 1:
 *
 * Input: circles = [[2,2,1]]
 * Output: 5
 * Explanation:
 * The figure above shows the given circle.
 * The lattice points present inside the circle are (1, 2), (2, 1), (2, 2), (2, 3), and (3, 2) and are shown
 * in green.
 * Other points such as (1, 1) and (1, 3), which are shown in red, are not considered inside the circle.
 * Hence, the number of lattice points present inside at least one circle is 5.
 *
 * Example 2:
 *
 * Input: circles = [[2,2,2],[3,4,1]]
 * Output: 16
 * Explanation:
 * The figure above shows the given circles.
 * There are exactly 16 lattice points which are present inside at least one circle.
 * Some of them are (0, 2), (2, 0), (2, 4), (3, 2), and (4, 4).
 *
 * Constraints:
 *
 * - 1 <= circles.length <= 200
 *
 * - circles[i].length == 3
 *
 * - 1 <= x_i, y_i <= 100
 *
 * - 1 <= r_i <= min(x_i, y_i)
 */
public class Solution2249_CountLatticePointsInsideACircle_Approach3 {
    // Check if point (x, y) lies inside or on the circle centered at (x1, y1) with radius r
    private boolean inside(int x1, int y1, int x, int y, int r) {
        return (long)(x - x1) * (x - x1) + (long)(y - y1) * (y - y1) <= (long)r * r;
    }

    public int countLatticePoints(int[][] circles) {
        Set<String> points = new HashSet<>();

        for (int[] c : circles) {
            int a = c[0];
            int b = c[1];
            int r = c[2];

            for (int x = a - r; x <= a + r; x++) {
                for (int y = b - r; y <= b + r; y++) {
                    if (inside(a, b, x, y, r)) {
                        points.add(x + "," + y);
                    }
                }
            }
        }

        return points.size();
    }
}
