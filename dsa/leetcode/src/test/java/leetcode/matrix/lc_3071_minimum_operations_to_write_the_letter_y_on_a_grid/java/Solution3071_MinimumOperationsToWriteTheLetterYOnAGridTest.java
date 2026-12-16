package leetcode.matrix.lc_3071_minimum_operations_to_write_the_letter_y_on_a_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid}.
 * Problem: Minimum Operations to Write the Letter Y on a Grid - https://leetcode.com/problems/minimum-operations-to-write-the-letter-y-on-a-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3071_MinimumOperationsToWriteTheLetterYOnAGridTest {

    private final Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid solution = new Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,2,2],[1,1,0],[0,1,0]]
        // Output: 3
        int[][] grid = new int[][]{{1, 2, 2}, {1, 1, 0}, {0, 1, 0}};
        int expected = 3;

        int actual = solution.minimumOperationsToWriteY(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[0,1,0,1,0],[2,1,0,1,2],[2,2,2,0,1],[2,2,2,2,2],[2,1,2,2,2]]
        // Output: 12
        int[][] grid = new int[][]{{0, 1, 0, 1, 0}, {2, 1, 0, 1, 2}, {2, 2, 2, 0, 1}, {2, 2, 2, 2, 2}, {2, 1, 2, 2, 2}};
        int expected = 12;

        int actual = solution.minimumOperationsToWriteY(grid);

        assertEquals(expected, actual);
    }
}
