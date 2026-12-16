package leetcode.matrix.lc_2257_count_unguarded_cells_in_the_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2257_CountUnguardedCellsInTheGrid_Approach2}.
 * Problem: Count Unguarded Cells in the Grid - https://leetcode.com/problems/count-unguarded-cells-in-the-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2257_CountUnguardedCellsInTheGrid_Approach2Test {

    private final Solution2257_CountUnguardedCellsInTheGrid_Approach2 solution = new Solution2257_CountUnguardedCellsInTheGrid_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  m = 4, n = 6, guards = [[0,0],[1,1],[2,3]], walls = [[0,1],[2,2],[1,4]]
        // Output: 7
        int m = 4;
        int n = 6;
        int[][] guards = new int[][]{{0, 0}, {1, 1}, {2, 3}};
        int[][] walls = new int[][]{{0, 1}, {2, 2}, {1, 4}};
        int expected = 7;

        int actual = solution.countUnguarded(m, n, guards, walls);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  m = 3, n = 3, guards = [[1,1]], walls = [[0,1],[1,0],[2,1],[1,2]]
        // Output: 4
        int m = 3;
        int n = 3;
        int[][] guards = new int[][]{{1, 1}};
        int[][] walls = new int[][]{{0, 1}, {1, 0}, {2, 1}, {1, 2}};
        int expected = 4;

        int actual = solution.countUnguarded(m, n, guards, walls);

        assertEquals(expected, actual);
    }
}
