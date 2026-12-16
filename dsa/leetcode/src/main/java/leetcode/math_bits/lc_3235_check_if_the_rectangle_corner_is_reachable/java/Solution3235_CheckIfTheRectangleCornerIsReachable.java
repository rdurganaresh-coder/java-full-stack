package leetcode.math_bits.lc_3235_check_if_the_rectangle_corner_is_reachable.java;

// Problem: Check if the Rectangle Corner Is Reachable
// Approach 1/1: DFS + Mathematics | beats 100% java solution
// Source: https://leetcode.com/problems/check-if-the-rectangle-corner-is-reachable/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3235 - Check if the Rectangle Corner Is Reachable (Hard)
 *
 * You are given two positive integers xCorner and yCorner, and a 2D array circles, where circles[i] = [x_i,
 * y_i, r_i] denotes a circle with center at (x_i, y_i) and radius r_i.
 *
 * There is a rectangle in the coordinate plane with its bottom left corner at the origin and top right
 * corner at the coordinate (xCorner, yCorner). You need to check whether there is a path from the bottom
 * left corner to the top right corner such that the entire path lies inside the rectangle, does not touch
 * or lie inside any circle, and touches the rectangle only at the two corners.
 *
 * Return true if such a path exists, and false otherwise.
 *
 * Example 1:
 *
 * Input: xCorner = 3, yCorner = 4, circles = [[2,1,1]]
 *
 * Output: true
 *
 * Explanation:
 *
 * The black curve shows a possible path between (0, 0) and (3, 4).
 *
 * Example 2:
 *
 * Input: xCorner = 3, yCorner = 3, circles = [[1,1,2]]
 *
 * Output: false
 *
 * Explanation:
 *
 * No path exists from (0, 0) to (3, 3).
 *
 * Example 3:
 *
 * Input: xCorner = 3, yCorner = 3, circles = [[2,1,1],[1,2,1]]
 *
 * Output: false
 *
 * Explanation:
 *
 * No path exists from (0, 0) to (3, 3).
 *
 * Example 4:
 *
 * Input: xCorner = 4, yCorner = 4, circles = [[5,5,1]]
 *
 * Output: true
 *
 * Explanation:
 *
 * Constraints:
 *
 * - 3 <= xCorner, yCorner <= 10^9
 *
 * - 1 <= circles.length <= 1000
 *
 * - circles[i].length == 3
 *
 * - 1 <= x_i, y_i, r_i <= 10^9
 */
public class Solution3235_CheckIfTheRectangleCornerIsReachable {
    private int[][] circles;
    private int xCorner, yCorner;
    private boolean[] vis;

    public boolean canReachCorner(int xCorner, int yCorner, int[][] circles) {
        int n = circles.length;
        this.circles = circles;
        this.xCorner = xCorner;
        this.yCorner = yCorner;
        vis = new boolean[n];
        for (int i = 0; i < n; ++i) {
            var c = circles[i];
            int x = c[0], y = c[1], r = c[2];
            if (inCircle(0, 0, x, y, r) || inCircle(xCorner, yCorner, x, y, r)) {
                return false;
            }
            if (!vis[i] && crossLeftTop(x, y, r) && dfs(i)) {
                return false;
            }
        }
        return true;
    }

    private boolean inCircle(long x, long y, long cx, long cy, long r) {
        return (x - cx) * (x - cx) + (y - cy) * (y - cy) <= r * r;
    }

    private boolean crossLeftTop(long cx, long cy, long r) {
        boolean a = Math.abs(cx) <= r && (cy >= 0 && cy <= yCorner);
        boolean b = Math.abs(cy - yCorner) <= r && (cx >= 0 && cx <= xCorner);
        return a || b;
    }

    private boolean crossRightBottom(long cx, long cy, long r) {
        boolean a = Math.abs(cx - xCorner) <= r && (cy >= 0 && cy <= yCorner);
        boolean b = Math.abs(cy) <= r && (cx >= 0 && cx <= xCorner);
        return a || b;
    }

    private boolean dfs(int i) {
        var c = circles[i];
        long x1 = c[0], y1 = c[1], r1 = c[2];
        if (crossRightBottom(x1, y1, r1)) {
            return true;
        }
        vis[i] = true;
        for (int j = 0; j < circles.length; ++j) {
            var c2 = circles[j];
            long x2 = c2[0], y2 = c2[1], r2 = c2[2];
            if (vis[j]) {
                continue;
            }
            if ((x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2) > (r1 + r2) * (r1 + r2)) {
                continue;
            }
            if (x1 * r2 + x2 * r1 < (r1 + r2) * xCorner && y1 * r2 + y2 * r1 < (r1 + r2) * yCorner
                && dfs(j)) {
                return true;
            }
        }
        return false;
    }
}
