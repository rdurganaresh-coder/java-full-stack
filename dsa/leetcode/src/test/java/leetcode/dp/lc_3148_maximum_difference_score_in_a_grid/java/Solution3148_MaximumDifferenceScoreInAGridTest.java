package leetcode.dp.lc_3148_maximum_difference_score_in_a_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3148_MaximumDifferenceScoreInAGrid}.
 * Problem: Maximum Difference Score in a Grid - https://leetcode.com/problems/maximum-difference-score-in-a-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3148_MaximumDifferenceScoreInAGridTest {

    private final Solution3148_MaximumDifferenceScoreInAGrid solution = new Solution3148_MaximumDifferenceScoreInAGrid();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[9,5,7,3],[8,9,6,1],[6,7,14,3],[2,5,3,1]]
        // Output: 9
        List<List<Integer>> grid = new ArrayList<>(List.of(List.of(9, 5, 7, 3), List.of(8, 9, 6, 1), List.of(6, 7, 14, 3), List.of(2, 5, 3, 1)));
        int expected = 9;

        int actual = solution.maxScore(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[4,3,2],[3,2,1]]
        // Output: -1
        List<List<Integer>> grid = new ArrayList<>(List.of(List.of(4, 3, 2), List.of(3, 2, 1)));
        int expected = -1;

        int actual = solution.maxScore(grid);

        assertEquals(expected, actual);
    }
}
