package leetcode.dp.lc_1937_maximum_number_of_points_with_cost.java;

// Problem: Maximum Number of Points with Cost
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/maximum-number-of-points-with-cost/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1937 - Maximum Number of Points with Cost (Medium)
 *
 * You are given an m x n integer matrix points (0-indexed). Starting with 0 points, you want to maximize
 * the number of points you can get from the matrix.
 *
 * To gain points, you must pick one cell in each row. Picking the cell at coordinates (r, c) will add
 * points[r][c] to your score.
 *
 * However, you will lose points if you pick a cell too far from the cell that you picked in the previous
 * row. For every two adjacent rows r and r + 1 (where 0 <= r < m - 1), picking cells at coordinates (r,
 * c_1) and (r + 1, c_2) will subtract abs(c_1 - c_2) from your score.
 *
 * Return the maximum number of points you can achieve.
 *
 * abs(x) is defined as:
 *
 * - x for x >= 0.
 *
 * - -x for x < 0.
 *
 * Example 1:
 *
 * Input: points = [[1,2,3],[1,5,1],[3,1,1]]
 * Output: 9
 * Explanation:
 * The blue cells denote the optimal cells to pick, which have coordinates (0, 2), (1, 1), and (2, 0).
 * You add 3 + 5 + 3 = 11 to your score.
 * However, you must subtract abs(2 - 1) + abs(1 - 0) = 2 from your score.
 * Your final score is 11 - 2 = 9.
 *
 * Example 2:
 *
 * Input: points = [[1,5],[2,3],[4,2]]
 * Output: 11
 * Explanation:
 * The blue cells denote the optimal cells to pick, which have coordinates (0, 1), (1, 1), and (2, 0).
 * You add 5 + 3 + 4 = 12 to your score.
 * However, you must subtract abs(1 - 1) + abs(1 - 0) = 1 from your score.
 * Your final score is 12 - 1 = 11.
 *
 * Constraints:
 *
 * - m == points.length
 *
 * - n == points[r].length
 *
 * - 1 <= m, n <= 10^5
 *
 * - 1 <= m * n <= 10^5
 *
 * - 0 <= points[r][c] <= 10^5
 */
public class Solution1937_MaximumNumberOfPointsWithCost_Approach1 {

    public long maxPoints(int[][] points) {
        int rows = points.length, cols = points[0].length;
        long[] previousRow = new long[cols];

        // Initialize the first row
        for (int col = 0; col < cols; ++col) {
            previousRow[col] = points[0][col];
        }

        // Process each row
        for (int row = 0; row < rows - 1; ++row) {
            long[] leftMax = new long[cols];
            long[] rightMax = new long[cols];
            long[] currentRow = new long[cols];

            // Calculate left-to-right maximum
            leftMax[0] = previousRow[0];
            for (int col = 1; col < cols; ++col) {
                leftMax[col] = Math.max(leftMax[col - 1] - 1, previousRow[col]);
            }

            // Calculate right-to-left maximum
            rightMax[cols - 1] = previousRow[cols - 1];
            for (int col = cols - 2; col >= 0; --col) {
                rightMax[col] = Math.max(
                    rightMax[col + 1] - 1,
                    previousRow[col]
                );
            }

            // Calculate the current row's maximum points
            for (int col = 0; col < cols; ++col) {
                currentRow[col] = points[row + 1][col] +
                Math.max(leftMax[col], rightMax[col]);
            }

            // Update previousRow for the next iteration
            previousRow = currentRow;
        }

        // Find the maximum value in the last processed row
        long maxPoints = 0;
        for (int col = 0; col < cols; ++col) {
            maxPoints = Math.max(maxPoints, previousRow[col]);
        }

        return maxPoints;
    }
}
