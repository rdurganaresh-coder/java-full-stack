package leetcode.matrix.lc_2133_check_if_every_row_and_column_contains_all_numbers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2133_CheckIfEveryRowAndColumnContainsAllNumbers}.
 * Problem: Check if Every Row and Column Contains All Numbers - https://leetcode.com/problems/check-if-every-row-and-column-contains-all-numbers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2133_CheckIfEveryRowAndColumnContainsAllNumbersTest {

    private final Solution2133_CheckIfEveryRowAndColumnContainsAllNumbers solution = new Solution2133_CheckIfEveryRowAndColumnContainsAllNumbers();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matrix = [[1,2,3],[3,1,2],[2,3,1]]
        // Output: true
        int[][] matrix = new int[][]{{1, 2, 3}, {3, 1, 2}, {2, 3, 1}};
        boolean expected = true;

        boolean actual = solution.checkValid(matrix);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matrix = [[1,1,1],[1,2,3],[1,2,3]]
        // Output: false
        int[][] matrix = new int[][]{{1, 1, 1}, {1, 2, 3}, {1, 2, 3}};
        boolean expected = false;

        boolean actual = solution.checkValid(matrix);

        assertEquals(expected, actual);
    }
}
