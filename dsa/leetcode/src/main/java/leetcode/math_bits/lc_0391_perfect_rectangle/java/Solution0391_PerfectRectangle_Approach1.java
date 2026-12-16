package leetcode.math_bits.lc_0391_perfect_rectangle.java;

// Problem: Perfect Rectangle
// Approach 1/3: Verify Perfect Rectangle Cover Using Area and Corner Validation
// Source: https://leetcode.com/problems/perfect-rectangle/

import java.util.*;

import java.util.HashSet;

/**
 * [PROBLEM STATEMENT]
 * #391 - Perfect Rectangle (Hard)
 *
 * Given an array rectangles where rectangles[i] = [x_i, y_i, a_i, b_i] represents an axis-aligned
 * rectangle. The bottom-left point of the rectangle is (x_i, y_i) and the top-right point of it is (a_i,
 * b_i).
 *
 * Return true if all the rectangles together form an exact cover of a rectangular region.
 *
 * Example 1:
 *
 * Input: rectangles = [[1,1,3,3],[3,1,4,2],[3,2,4,4],[1,3,2,4],[2,3,3,4]]
 * Output: true
 * Explanation: All 5 rectangles together form an exact cover of a rectangular region.
 *
 * Example 2:
 *
 * Input: rectangles = [[1,1,2,3],[1,3,2,4],[3,1,4,2],[3,2,4,4]]
 * Output: false
 * Explanation: Because there is a gap between the two rectangular regions.
 *
 * Example 3:
 *
 * Input: rectangles = [[1,1,3,3],[3,1,4,2],[1,3,2,4],[2,2,4,4]]
 * Output: false
 * Explanation: Because two of the rectangles overlap with each other.
 *
 * Constraints:
 *
 * - 1 <= rectangles.length <= 2 * 10^4
 *
 * - rectangles[i].length == 4
 *
 * - -10^5 <= x_i < a_i <= 10^5
 *
 * - -10^5 <= y_i < b_i <= 10^5
 */
public class Solution0391_PerfectRectangle_Approach1 {
    public boolean isRectangleCover(int[][] rectangles) {
        int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE, maxY = Integer.MIN_VALUE;
        long totalArea = 0;

        HashSet<String> cornerSet = new HashSet<>();

        for (int[] rect : rectangles) {
            int x1 = rect[0], y1 = rect[1];
            int x2 = rect[2], y2 = rect[3];
            minX = Math.min(minX, x1);
            minY = Math.min(minY, y1);
            maxX = Math.max(maxX, x2);
            maxY = Math.max(maxY, y2);
            totalArea += (long) (x2 - x1) * (y2 - y1);
            String[] corners = {
                x1 + "," + y1, x1 + "," + y2,
                x2 + "," + y1, x2 + "," + y2
            };

            for (String corner : corners) {
                if (!cornerSet.add(corner)) {
                    cornerSet.remove(corner);
                }
            }
        }
        long boundingArea = (long) (maxX - minX) * (maxY - minY);
        if (totalArea != boundingArea) return false;

        if (cornerSet.size() != 4 || 
            !cornerSet.contains(minX + "," + minY) ||
            !cornerSet.contains(minX + "," + maxY) ||
            !cornerSet.contains(maxX + "," + minY) ||
            !cornerSet.contains(maxX + "," + maxY)) {
            return false;
        }

        return true;
    }
}
