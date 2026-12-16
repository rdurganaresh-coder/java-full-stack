package leetcode.math_bits.lc_1401_circle_and_rectangle_overlapping.java;

// Problem: Circle and Rectangle Overlapping
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/circle-and-rectangle-overlapping/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1401 - Circle and Rectangle Overlapping (Medium)
 *
 * You are given a circle represented by its radius radius and center coordinates (xCenter, yCenter). You
 * are also given an axis-aligned rectangle represented by (x1, y1, x2, y2), where (x1, y1) is the bottom-
 * left corner and (x2, y2) is the top-right corner of the rectangle.
 *
 * Return true if the circle and rectangle overlap; otherwise, return false.
 *
 * Two shapes overlap if they share at least one point. Points on the boundaries are included, so touching
 * at a single point also counts as overlapping.
 *
 * Example 1:
 *
 * Input: radius = 1, xCenter = 0, yCenter = 0, x1 = 1, y1 = -1, x2 = 3, y2 = 1
 *
 * Output: true
 *
 * Explanation:
 *
 * - The circle is centered at (0, 0) with radius 1, and the rectangle extends from (1, -1) to (3, 1).
 *
 * - The circle and rectangle touch at the point (1, 0), which lies on the circle's boundary and the
 * rectangle's left edge.
 *
 * - Since they share at least one point, they overlap. Therefore, return true.
 *
 * Example 2:
 *
 * Input: radius = 1, xCenter = 1, yCenter = 1, x1 = 1, y1 = -3, x2 = 2, y2 = -1
 *
 * Output: false
 *
 * Explanation:
 *
 * - The circle is centered at (1, 1) with radius 1, while the rectangle extends from (1, -3) to (2, -1).
 *
 * - The closest point on the rectangle to the circle's center is (1, -1). The distance between these points
 * is 2, which is greater than the circle's radius of 1.
 *
 * - Since the circle cannot reach the rectangle, they do not overlap. Therefore, return false.
 *
 * Example 3:
 *
 * Input: radius = 1, xCenter = 0, yCenter = 0, x1 = -1, y1 = 0, x2 = 0, y2 = 1
 *
 * Output: true
 *
 * Explanation:
 *
 * - The circle is centered at (0, 0) with radius 1, and the rectangle extends from (-1, 0) to (0, 1).
 *
 * - The point (0, 0) is both the center of the circle and the bottom-right corner of the rectangle.
 *
 * - Since this point belongs to both shapes, they overlap. Therefore, return true.
 *
 * Constraints:
 *
 * - 1 <= radius <= 2000
 *
 * - -10^4 <= xCenter, yCenter <= 10^4
 *
 * - -10^4 <= x1 < x2 <= 10^4
 *
 * - -10^4 <= y1 < y2 <= 10^4
 */
public class Solution1401_CircleAndRectangleOverlapping_Approach1 {

    public boolean checkOverlap(
        int radius,
        int xCenter,
        int yCenter,
        int x1,
        int y1,
        int x2,
        int y2
    ) {
        /* The center of the circle is inside the rectangle */
        if (x1 <= xCenter && xCenter <= x2 && y1 <= yCenter && yCenter <= y2) {
            return true;
        }
        /* The center of the circle is above the rectangle */
        if (
            x1 <= xCenter &&
            xCenter <= x2 &&
            y2 <= yCenter &&
            yCenter <= y2 + radius
        ) {
            return true;
        }
        /* The center of the circle is below the rectangle */
        if (
            x1 <= xCenter &&
            xCenter <= x2 &&
            y1 - radius <= yCenter &&
            yCenter <= y1
        ) {
            return true;
        }
        /* The center of the circle is to the left of the rectangle */
        if (
            x1 - radius <= xCenter &&
            xCenter <= x1 &&
            y1 <= yCenter &&
            yCenter <= y2
        ) {
            return true;
        }
        /* The center of the circle is to the right of the rectangle */
        if (
            x2 <= xCenter &&
            xCenter <= x2 + radius &&
            y1 <= yCenter &&
            yCenter <= y2
        ) {
            return true;
        }
        /* The upper-left corner of the rectangle */
        if (distance(xCenter, yCenter, x1, y2) <= radius * radius) {
            return true;
        }
        /* The lower-left corner of the rectangle */
        if (distance(xCenter, yCenter, x1, y1) <= radius * radius) {
            return true;
        }
        /* The upper-right corner of the rectangle */
        if (distance(xCenter, yCenter, x2, y2) <= radius * radius) {
            return true;
        }
        /* The lower-right corner of the rectangle */
        if (distance(xCenter, yCenter, x2, y1) <= radius * radius) {
            return true;
        }
        /* No intersection */
        return false;
    }

    public long distance(int ux, int uy, int vx, int vy) {
        return (long) Math.pow(ux - vx, 2) + (long) Math.pow(uy - vy, 2);
    }
}
