package leetcode.heaps.lc_2500_delete_greatest_value_in_each_row.java;

// Problem: Delete Greatest Value in Each Row
// Approach 1/1: ✅ Fast and Clear with Iterations in Tables and Step-by-Step Explanations
// Source: https://leetcode.com/problems/delete-greatest-value-in-each-row/

import java.util.*;

import java.util.Arrays; // Import the Arrays class to use sorting functions

/**
 * [PROBLEM STATEMENT]
 * #2500 - Delete Greatest Value in Each Row (Easy)
 *
 * You are given an m x n matrix grid consisting of positive integers.
 *
 * Perform the following operation until grid becomes empty:
 *
 * - Delete the element with the greatest value from each row. If multiple such elements exist, delete any
 * of them.
 *
 * - Add the maximum of deleted elements to the answer.
 *
 * Note that the number of columns decreases by one after each operation.
 *
 * Return the answer after performing the operations described above.
 *
 * Example 1:
 *
 * Input: grid = [[1,2,4],[3,3,1]]
 * Output: 8
 * Explanation: The diagram above shows the removed values in each step.
 * - In the first operation, we remove 4 from the first row and 3 from the second row (notice that, there
 * are two cells with value 3 and we can remove any of them). We add 4 to the answer.
 * - In the second operation, we remove 2 from the first row and 3 from the second row. We add 3 to the answer.
 * - In the third operation, we remove 1 from the first row and 1 from the second row. We add 1 to the answer.
 * The final answer = 4 + 3 + 1 = 8.
 *
 * Example 2:
 *
 * Input: grid = [[10]]
 * Output: 10
 * Explanation: The diagram above shows the removed values in each step.
 * - In the first operation, we remove 10 from the first row. We add 10 to the answer.
 * The final answer = 10.
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[i].length
 *
 * - 1 <= m, n <= 50
 *
 * - 1 <= grid[i][j] <= 100
 */
public class Solution2500_DeleteGreatestValueInEachRow {
    public int deleteGreatestValue(int[][] grid) {
        // 'grid' is the 2D array (matrix) of numbers we're working with.

        int m = grid.length;       // 'm' stores the number of rows in the grid.
        int n = grid[0].length;    // 'n' stores the number of columns in the grid (assuming all rows have the same length).
        int sum = 0;                // 'sum' will accumulate the maximum values we find in each column.  We start it at zero.

        // First, we sort each row of the grid in ascending order. 🚀
        // This makes it easy to find the "deleted" greatest value in each round.
        for (int[] row : grid) {
            Arrays.sort(row); // Sorts the current row in ascending order.
        }

        // Now, we iterate through each column of the sorted grid. 🏢
        for (int j = 0; j < n; j++) {
            int maxVal = 0; // 'maxVal' will store the maximum value found in the current column.

            // For each column, we iterate through each row to find the maximum value. 🔎
            for (int i = 0; i < m; i++) {
                maxVal = Math.max(maxVal, grid[i][j]); // Update maxVal if the current element is larger.
            }

            sum += maxVal; // Add the maximum value of the current column to the total sum. ➕
        }

        return sum; // Return the final sum of all the maximum values. 🎉
    }
}
