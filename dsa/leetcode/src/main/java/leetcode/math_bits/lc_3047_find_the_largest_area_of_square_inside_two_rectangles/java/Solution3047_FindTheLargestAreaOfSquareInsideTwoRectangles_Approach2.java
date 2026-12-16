package leetcode.math_bits.lc_3047_find_the_largest_area_of_square_inside_two_rectangles.java;

// Problem: Find the Largest Area of Square Inside Two Rectangles
// Approach 2/3: ✅ Simple and logical Solution with explanation || C++ , Java
// Source: https://leetcode.com/problems/find-the-largest-area-of-square-inside-two-rectangles/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3047 - Find the Largest Area of Square Inside Two Rectangles (Medium)
 *
 * There exist n rectangles in a 2D plane with edges parallel to the x and y axis. You are given two 2D
 * integer arrays bottomLeft and topRight where bottomLeft[i] = [a_i, b_i] and topRight[i] = [c_i, d_i]
 * represent the bottom-left and top-right coordinates of the i^th rectangle, respectively.
 *
 * You need to find the maximum area of a square that can fit inside the intersecting region of at least two
 * rectangles. Return 0 if such a square does not exist.
 *
 * Example 1:
 *
 * Input: bottomLeft = [[1,1],[2,2],[3,1]], topRight = [[3,3],[4,4],[6,6]]
 *
 * Output: 1
 *
 * Explanation:
 *
 * A square with side length 1 can fit inside either the intersecting region of rectangles 0 and 1 or the
 * intersecting region of rectangles 1 and 2. Hence the maximum area is 1. It can be shown that a square
 * with a greater side length can not fit inside any intersecting region of two rectangles.
 *
 * Example 2:
 *
 * Input: bottomLeft = [[1,1],[1,3],[1,5]], topRight = [[5,5],[5,7],[5,9]]
 *
 * Output: 4
 *
 * Explanation:
 *
 * A square with side length 2 can fit inside either the intersecting region of rectangles 0 and 1 or the
 * intersecting region of rectangles 1 and 2. Hence the maximum area is 2 * 2 = 4. It can be shown that a
 * square with a greater side length can not fit inside any intersecting region of two rectangles.
 *
 * Example 3:
 *
 * Input: bottomLeft = [[1,1],[2,2],[1,2]], topRight = [[3,3],[4,4],[3,4]]
 *
 * Output: 1
 *
 * Explanation:
 *
 * A square with side length 1 can fit inside the intersecting region of any two rectangles. Also, no larger
 * square can, so the maximum area is 1. Note that the region can be formed by the intersection of more than
 * 2 rectangles.
 *
 * Example 4:
 *
 * Input: bottomLeft = [[1,1],[3,3],[3,1]], topRight = [[2,2],[4,4],[4,2]]
 *
 * Output: 0
 *
 * Explanation:
 *
 * No pair of rectangles intersect, hence, the answer is 0.
 *
 * Constraints:
 *
 * - n == bottomLeft.length == topRight.length
 *
 * - 2 <= n <= 10^3
 *
 * - bottomLeft[i].length == topRight[i].length == 2
 *
 * - 1 <= bottomLeft[i][0], bottomLeft[i][1] <= 10^7
 *
 * - 1 <= topRight[i][0], topRight[i][1] <= 10^7
 *
 * - bottomLeft[i][0] < topRight[i][0]
 *
 * - bottomLeft[i][1] < topRight[i][1]
 */
public class Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach2 {
    public long largestSquareArea(int[][] bottomLeft, int[][] topRight) {
        long maxSide = 0;
        int n = bottomLeft.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                // Find intersection boundaries
                // Use Math.max for lower bounds (left, bottom)
                // Use Math.min for upper bounds (right, top)
                int x1 = Math.max(bottomLeft[i][0], bottomLeft[j][0]);
                int y1 = Math.max(bottomLeft[i][1], bottomLeft[j][1]);
                int x2 = Math.min(topRight[i][0], topRight[j][0]);
                int y2 = Math.min(topRight[i][1], topRight[j][1]);

                // Width and Height of the intersection rectangle
                long width = x2 - x1;
                long height = y2 - y1;

                // If valid intersection (width and height > 0)
                if (width > 0 && height > 0) {
                    long side = Math.min(width, height);
                    maxSide = Math.max(maxSide, side);
                }
            }
        }

        return maxSide * maxSide;
    }
}
