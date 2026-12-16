package leetcode.math_bits.lc_1037_valid_boomerang.java;

// Problem: Valid Boomerang
// Approach 1/1: 100 % Beats || Simple || One Line of Code
// Source: https://leetcode.com/problems/valid-boomerang/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1037 - Valid Boomerang (Easy)
 *
 * Given an array points where points[i] = [x_i, y_i] represents a point on the X-Y plane, return true if
 * these points are a boomerang.
 *
 * A boomerang is a set of three points that are all distinct and not in a straight line.
 *
 * Example 1:
 *
 * Input: points = [[1,1],[2,3],[3,2]]
 * Output: true
 *
 * Example 2:
 *
 * Input: points = [[1,1],[2,2],[3,3]]
 * Output: false
 *
 * Constraints:
 *
 * - points.length == 3
 *
 * - points[i].length == 2
 *
 * - 0 <= x_i, y_i <= 100
 */
public class Solution1037_ValidBoomerang {
    public boolean isBoomerang(int[][] pt) {
        
        return (pt[0][0] * (pt[1][1] - pt[2][1]) +
                   pt[1][0] * (pt[2][1] - pt[0][1]) +
                   pt[2][0] * (pt[0][1] - pt[1][1])) != 0;
    }
}
