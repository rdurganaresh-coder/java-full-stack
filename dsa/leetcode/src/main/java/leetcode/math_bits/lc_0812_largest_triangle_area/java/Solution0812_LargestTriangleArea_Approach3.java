package leetcode.math_bits.lc_0812_largest_triangle_area.java;

// Problem: Largest Triangle Area
// Approach 3/3: A detailed Shoelace Formula explanation | Multiple Languages ✅
// Source: https://leetcode.com/problems/largest-triangle-area/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #812 - Largest Triangle Area (Easy)
 *
 * Given an array of points on the X-Y plane points where points[i] = [x_i, y_i], return the area of the
 * largest triangle that can be formed by any three different points. Answers within 10^-5 of the actual
 * answer will be accepted.
 *
 * Example 1:
 *
 * Input: points = [[0,0],[0,1],[1,0],[0,2],[2,0]]
 * Output: 2.00000
 * Explanation: The five points are shown in the above figure. The red triangle is the largest.
 *
 * Example 2:
 *
 * Input: points = [[1,0],[0,0],[0,1]]
 * Output: 0.50000
 *
 * Constraints:
 *
 * - 3 <= points.length <= 50
 *
 * - -50 <= x_i, y_i <= 50
 *
 * - All the given points are unique.
 */
public class Solution0812_LargestTriangleArea_Approach3 {
    public double largestTriangleArea(int[][] p) {
        double ans = 0;
        int n = p.length;
        // brute force all triplets
        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                for (int k = j+1; k < n; k++) {
                    int x1 = p[i][0], y1 = p[i][1];
                    int x2 = p[j][0], y2 = p[j][1];
                    int x3 = p[k][0], y3 = p[k][1];
                    // shoelace formula
                    double area = 0.5 * Math.abs(
                        x1*(y2-y3) + x2*(y3-y1) + x3*(y1-y2)
                    );
                    ans = Math.max(ans, area);
                }
            }
        }
        return ans;
    }
}
