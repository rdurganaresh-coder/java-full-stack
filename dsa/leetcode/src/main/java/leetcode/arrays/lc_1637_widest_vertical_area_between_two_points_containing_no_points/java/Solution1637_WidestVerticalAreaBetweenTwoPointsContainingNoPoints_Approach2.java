package leetcode.arrays.lc_1637_widest_vertical_area_between_two_points_containing_no_points.java;

// Problem: Widest Vertical Area Between Two Points Containing No Points
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/widest-vertical-area-between-two-points-containing-no-points/

import java.util.*;

/*--------------------------------
  Time Complexity: O(nlog(n))
  Space Complexity: O(1) 
---------------------------------*/  
/**
 * [PROBLEM STATEMENT]
 * #1637 - Widest Vertical Area Between Two Points Containing No Points (Easy)
 *
 * Given n points on a 2D plane where points[i] = [x_i, y_i], Return the widest vertical area between two
 * points such that no points are inside the area.
 *
 * A vertical area is an area of fixed-width extending infinitely along the y-axis (i.e., infinite height).
 * The widest vertical area is the one with the maximum width.
 *
 * Note that points on the edge of a vertical area are not considered included in the area.
 *
 * Example 1:
 *
 * Input: points = [[8,7],[9,9],[7,4],[9,7]]
 * Output: 1
 * Explanation: Both the red and the blue area are optimal.
 *
 * Example 2:
 *
 * Input: points = [[3,1],[9,0],[1,0],[1,4],[5,3],[8,8]]
 * Output: 3
 *
 * Constraints:
 *
 * - n == points.length
 *
 * - 2 <= n <= 10^5
 *
 * - points[i].length == 2
 *
 * - 0 <= x_i, y_i <= 10^9
 */
public class Solution1637_WidestVerticalAreaBetweenTwoPointsContainingNoPoints_Approach2 {
    public int maxWidthOfVerticalArea(int[][] points) {
        Arrays.sort(points, (p1, p2) -> p1[0] - p2[0]);

        int res = 0;
        for(int i = 1; i < points.length; i++){
            res = Math.max(res, points[i][0] - points[i-1][0]);
        }
        return res;
    }
}
