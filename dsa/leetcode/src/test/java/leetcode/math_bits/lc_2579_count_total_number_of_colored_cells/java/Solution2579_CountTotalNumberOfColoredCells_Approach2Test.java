package leetcode.math_bits.lc_2579_count_total_number_of_colored_cells.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2579_CountTotalNumberOfColoredCells_Approach2}.
 * Problem: Count Total Number of Colored Cells - https://leetcode.com/problems/count-total-number-of-colored-cells/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2579_CountTotalNumberOfColoredCells_Approach2Test {

    private final Solution2579_CountTotalNumberOfColoredCells_Approach2 solution = new Solution2579_CountTotalNumberOfColoredCells_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1
        // Output: 1
        int n = 1;
        long expected = 1L;

        long actual = solution.coloredCells(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2
        // Output: 5
        int n = 2;
        long expected = 5L;

        long actual = solution.coloredCells(n);

        assertEquals(expected, actual);
    }
}
