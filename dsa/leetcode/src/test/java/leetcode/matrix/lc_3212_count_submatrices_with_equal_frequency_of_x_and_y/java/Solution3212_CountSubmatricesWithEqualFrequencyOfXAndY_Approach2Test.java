package leetcode.matrix.lc_3212_count_submatrices_with_equal_frequency_of_x_and_y.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach2}.
 * Problem: Count Submatrices With Equal Frequency of X and Y - https://leetcode.com/problems/count-submatrices-with-equal-frequency-of-x-and-y/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach2Test {

    private final Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach2 solution = new Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [["X","Y","."],["Y",".","."]]
        // Output: 3
        char[][] grid = new char[][]{{'X', 'Y', '.'}, {'Y', '.', '.'}};
        int expected = 3;

        int actual = solution.numberOfSubmatrices(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [["X","X"],["X","Y"]]
        // Output: 0
        char[][] grid = new char[][]{{'X', 'X'}, {'X', 'Y'}};
        int expected = 0;

        int actual = solution.numberOfSubmatrices(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[".","."],[".","."]]
        // Output: 0
        char[][] grid = new char[][]{{'.', '.'}, {'.', '.'}};
        int expected = 0;

        int actual = solution.numberOfSubmatrices(grid);

        assertEquals(expected, actual);
    }
}
