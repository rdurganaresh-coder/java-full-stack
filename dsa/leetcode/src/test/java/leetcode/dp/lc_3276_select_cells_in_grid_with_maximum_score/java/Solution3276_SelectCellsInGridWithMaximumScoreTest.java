package leetcode.dp.lc_3276_select_cells_in_grid_with_maximum_score.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3276_SelectCellsInGridWithMaximumScore}.
 * Problem: Select Cells in Grid With Maximum Score - https://leetcode.com/problems/select-cells-in-grid-with-maximum-score/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3276_SelectCellsInGridWithMaximumScoreTest {

    private final Solution3276_SelectCellsInGridWithMaximumScore solution = new Solution3276_SelectCellsInGridWithMaximumScore();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,2,3],[4,3,2],[1,1,1]]
        // Output: 8
        List<List<Integer>> grid = new ArrayList<>(List.of(List.of(1, 2, 3), List.of(4, 3, 2), List.of(1, 1, 1)));
        int expected = 8;

        int actual = solution.maxScore(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[8,7,6],[8,3,2]]
        // Output: 15
        List<List<Integer>> grid = new ArrayList<>(List.of(List.of(8, 7, 6), List.of(8, 3, 2)));
        int expected = 15;

        int actual = solution.maxScore(grid);

        assertEquals(expected, actual);
    }
}
