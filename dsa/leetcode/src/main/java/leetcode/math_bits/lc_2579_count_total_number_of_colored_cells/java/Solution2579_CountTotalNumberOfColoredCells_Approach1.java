package leetcode.math_bits.lc_2579_count_total_number_of_colored_cells.java;

// Problem: Count Total Number of Colored Cells
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/count-total-number-of-colored-cells/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2579 - Count Total Number of Colored Cells (Medium)
 *
 * There exists an infinitely large two-dimensional grid of uncolored unit cells. You are given a positive
 * integer n, indicating that you must do the following routine for n minutes:
 *
 * - At the first minute, color any arbitrary unit cell blue.
 *
 * - Every minute thereafter, color blue every uncolored cell that touches a blue cell.
 *
 * Below is a pictorial representation of the state of the grid after minutes 1, 2, and 3.
 *
 * Return the number of colored cells at the end of n minutes.
 *
 * Example 1:
 *
 * Input: n = 1
 * Output: 1
 * Explanation: After 1 minute, there is only 1 blue cell, so we return 1.
 *
 * Example 2:
 *
 * Input: n = 2
 * Output: 5
 * Explanation: After 2 minutes, there are 4 colored cells on the boundary and 1 in the center, so we return 5.
 *
 * Constraints:
 *
 * - 1 <= n <= 10^5
 */
public class Solution2579_CountTotalNumberOfColoredCells_Approach1 {

    public long coloredCells(int n) {
        long numBlueCells = 1;
        int addend = 4;

        // Iterate n - 1 times
        while (--n > 0) {
            // Add and update current multiple of 4
            numBlueCells += addend;
            addend += 4;
        }
        return numBlueCells;
    }
}
