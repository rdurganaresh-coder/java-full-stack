package leetcode.matrix.lc_3537_fill_a_special_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3537_FillASpecialGrid_Approach1}.
 * Problem: Fill a Special Grid - https://leetcode.com/problems/fill-a-special-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3537_FillASpecialGrid_Approach1Test {

    private final Solution3537_FillASpecialGrid_Approach1 solution = new Solution3537_FillASpecialGrid_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 0
        // Output: [[0]]
        int n = 0;
        int[][] expected = new int[][]{{0}};

        int[][] actual = solution.specialGrid(n);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1
        // Output: [[3,0],[2,1]]
        int n = 1;
        int[][] expected = new int[][]{{3, 0}, {2, 1}};

        int[][] actual = solution.specialGrid(n);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 2
        // Output: [[15,12,3,0],[14,13,2,1],[11,8,7,4],[10,9,6,5]]
        int n = 2;
        int[][] expected = new int[][]{{15, 12, 3, 0}, {14, 13, 2, 1}, {11, 8, 7, 4}, {10, 9, 6, 5}};

        int[][] actual = solution.specialGrid(n);

        assertArrayEquals(expected, actual);
    }
}
