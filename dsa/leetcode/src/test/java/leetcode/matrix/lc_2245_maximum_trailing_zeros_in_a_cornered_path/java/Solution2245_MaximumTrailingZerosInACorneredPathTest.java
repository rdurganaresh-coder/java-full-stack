package leetcode.matrix.lc_2245_maximum_trailing_zeros_in_a_cornered_path.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2245_MaximumTrailingZerosInACorneredPath}.
 * Problem: Maximum Trailing Zeros in a Cornered Path - https://leetcode.com/problems/maximum-trailing-zeros-in-a-cornered-path/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2245_MaximumTrailingZerosInACorneredPathTest {

    private final Solution2245_MaximumTrailingZerosInACorneredPath solution = new Solution2245_MaximumTrailingZerosInACorneredPath();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[23,17,15,3,20],[8,1,20,27,11],[9,4,6,2,21],[40,9,1,10,6],[22,7,4,5,3]]
        // Output: 3
        int[][] grid = new int[][]{{23, 17, 15, 3, 20}, {8, 1, 20, 27, 11}, {9, 4, 6, 2, 21}, {40, 9, 1, 10, 6}, {22, 7, 4, 5, 3}};
        int expected = 3;

        int actual = solution.maxTrailingZeros(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[4,3,2],[7,6,1],[8,8,8]]
        // Output: 0
        int[][] grid = new int[][]{{4, 3, 2}, {7, 6, 1}, {8, 8, 8}};
        int expected = 0;

        int actual = solution.maxTrailingZeros(grid);

        assertEquals(expected, actual);
    }
}
