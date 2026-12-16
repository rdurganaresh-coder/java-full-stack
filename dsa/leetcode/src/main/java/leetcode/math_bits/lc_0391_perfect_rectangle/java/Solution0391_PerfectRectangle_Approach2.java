package leetcode.math_bits.lc_0391_perfect_rectangle.java;

// Problem: Perfect Rectangle
// Approach 2/3: Java Best Solution
// Source: https://leetcode.com/problems/perfect-rectangle/

import java.util.*;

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
public class Solution0391_PerfectRectangle_Approach2 {
    public boolean isRectangleCover(int[][] rectangles) {
        TreeSet<int[]> set = new TreeSet<int[]>((a, b) -> {
            if (a[3] <= b[1]) return -1;
            else if (a[1] >= b[3]) return 1;
            else if (a[2] <= b[0]) return -1;
            else if (a[0] >= b[2]) return 1;
            else return 0;
        });
        int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE;
        int maxA = Integer.MIN_VALUE, maxB = Integer.MIN_VALUE;
        int totalArea = 0;
        for (int[] i : rectangles) {
            if (i[0] < minX) {
                minX = i[0];
            } if (i[1] < minY) {
                minY = i[1];
            } if (i[2] > maxA) {
                maxA = i[2];
            } if (i[3] > maxB) {
                maxB = i[3];
            }
            totalArea += (i[2] - i[0]) * (i[3] - i[1]);
            if (!set.add(i)) return false;
        }
        return totalArea == (maxA - minX) * (maxB - minY);
    }
}
