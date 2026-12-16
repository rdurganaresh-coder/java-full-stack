package leetcode.arrays.lc_2943_maximize_area_of_square_hole_in_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach2}.
 * Problem: Maximize Area of Square Hole in Grid - https://leetcode.com/problems/maximize-area-of-square-hole-in-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach2Test {

    private final Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach2 solution = new Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2, m = 1, hBars = [2,3], vBars = [2]
        // Output: 4
        int n = 2;
        int m = 1;
        int[] hBars = new int[]{2, 3};
        int[] vBars = new int[]{2};
        int expected = 4;

        int actual = solution.maximizeSquareHoleArea(n, m, hBars, vBars);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1, m = 1, hBars = [2], vBars = [2]
        // Output: 4
        int n = 1;
        int m = 1;
        int[] hBars = new int[]{2};
        int[] vBars = new int[]{2};
        int expected = 4;

        int actual = solution.maximizeSquareHoleArea(n, m, hBars, vBars);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 2, m = 3, hBars = [2,3], vBars = [2,4]
        // Output: 4
        int n = 2;
        int m = 3;
        int[] hBars = new int[]{2, 3};
        int[] vBars = new int[]{2, 4};
        int expected = 4;

        int actual = solution.maximizeSquareHoleArea(n, m, hBars, vBars);

        assertEquals(expected, actual);
    }
}
