package leetcode.math_bits.lc_0223_rectangle_area.java;

// Problem: Rectangle Area
// Approach 1/1: CPP/ JAVA ||🫅Geometry ||👍100% beats ||😊easy to understand
// Source: https://leetcode.com/problems/rectangle-area/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #223 - Rectangle Area (Medium)
 *
 * Given the coordinates of two rectilinear rectangles in a 2D plane, return the total area covered by the
 * two rectangles.
 *
 * The first rectangle is defined by its bottom-left corner (ax1, ay1) and its top-right corner (ax2, ay2).
 *
 * The second rectangle is defined by its bottom-left corner (bx1, by1) and its top-right corner (bx2, by2).
 *
 * Example 1:
 *
 * Input: ax1 = -3, ay1 = 0, ax2 = 3, ay2 = 4, bx1 = 0, by1 = -1, bx2 = 9, by2 = 2
 * Output: 45
 *
 * Example 2:
 *
 * Input: ax1 = -2, ay1 = -2, ax2 = 2, ay2 = 2, bx1 = -2, by1 = -2, bx2 = 2, by2 = 2
 * Output: 16
 *
 * Constraints:
 *
 * - -10^4 <= ax1 <= ax2 <= 10^4
 *
 * - -10^4 <= ay1 <= ay2 <= 10^4
 *
 * - -10^4 <= bx1 <= bx2 <= 10^4
 *
 * - -10^4 <= by1 <= by2 <= 10^4
 */
public class Solution0223_RectangleArea {
    public int computeArea(int ax1, int ay1, int ax2, int ay2,
                           int bx1, int by1, int bx2, int by2) {
        int area1 = (ax2 - ax1) * (ay2 - ay1);
        int area2 = (bx2 - bx1) * (by2 - by1);

        int widthOverlap = Math.max(0, Math.min(ax2, bx2) - Math.max(ax1, bx1));
        int heightOverlap = Math.max(0, Math.min(ay2, by2) - Math.max(ay1, by1));
        int overlapArea = widthOverlap * heightOverlap;

        return area1 + area2 - overlapArea;
    }
}
