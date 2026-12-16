package leetcode.matrix.lc_2352_equal_row_and_column_pairs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2352_EqualRowAndColumnPairs_Approach2}.
 * Problem: Equal Row and Column Pairs - https://leetcode.com/problems/equal-row-and-column-pairs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2352_EqualRowAndColumnPairs_Approach2Test {

    private final Solution2352_EqualRowAndColumnPairs_Approach2 solution = new Solution2352_EqualRowAndColumnPairs_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[3,2,1],[1,7,6],[2,7,7]]
        // Output: 1
        int[][] grid = new int[][]{{3, 2, 1}, {1, 7, 6}, {2, 7, 7}};
        int expected = 1;

        int actual = solution.equalPairs(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[3,1,2,2],[1,4,4,5],[2,4,2,2],[2,4,2,2]]
        // Output: 3
        int[][] grid = new int[][]{{3, 1, 2, 2}, {1, 4, 4, 5}, {2, 4, 2, 2}, {2, 4, 2, 2}};
        int expected = 3;

        int actual = solution.equalPairs(grid);

        assertEquals(expected, actual);
    }
}
