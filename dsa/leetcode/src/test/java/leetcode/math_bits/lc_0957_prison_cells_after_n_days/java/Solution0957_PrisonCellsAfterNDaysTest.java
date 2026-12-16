package leetcode.math_bits.lc_0957_prison_cells_after_n_days.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0957_PrisonCellsAfterNDays}.
 * Problem: Prison Cells After N Days - https://leetcode.com/problems/prison-cells-after-n-days/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0957_PrisonCellsAfterNDaysTest {

    private final Solution0957_PrisonCellsAfterNDays solution = new Solution0957_PrisonCellsAfterNDays();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  cells = [0,1,0,1,1,0,0,1], n = 7
        // Output: [0,0,1,1,0,0,0,0]
        int[] cells = new int[]{0, 1, 0, 1, 1, 0, 0, 1};
        int n = 7;
        int[] expected = new int[]{0, 0, 1, 1, 0, 0, 0, 0};

        int[] actual = solution.prisonAfterNDays(cells, n);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  cells = [1,0,0,1,0,0,1,0], n = 1000000000
        // Output: [0,0,1,1,1,1,1,0]
        int[] cells = new int[]{1, 0, 0, 1, 0, 0, 1, 0};
        int n = 1000000000;
        int[] expected = new int[]{0, 0, 1, 1, 1, 1, 1, 0};

        int[] actual = solution.prisonAfterNDays(cells, n);

        assertArrayEquals(expected, actual);
    }
}
