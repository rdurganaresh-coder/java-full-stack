package leetcode.dp.lc_2684_maximum_number_of_moves_in_a_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2684_MaximumNumberOfMovesInAGrid_Approach3}.
 * Problem: Maximum Number of Moves in a Grid - https://leetcode.com/problems/maximum-number-of-moves-in-a-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2684_MaximumNumberOfMovesInAGrid_Approach3Test {

    private final Solution2684_MaximumNumberOfMovesInAGrid_Approach3 solution = new Solution2684_MaximumNumberOfMovesInAGrid_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[2,4,3,5],[5,4,9,3],[3,4,2,11],[10,9,13,15]]
        // Output: 3
        int[][] grid = new int[][]{{2, 4, 3, 5}, {5, 4, 9, 3}, {3, 4, 2, 11}, {10, 9, 13, 15}};
        int expected = 3;

        int actual = solution.maxMoves(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[3,2,4],[2,1,9],[1,1,7]]
        // Output: 0
        int[][] grid = new int[][]{{3, 2, 4}, {2, 1, 9}, {1, 1, 7}};
        int expected = 0;

        int actual = solution.maxMoves(grid);

        assertEquals(expected, actual);
    }
}
