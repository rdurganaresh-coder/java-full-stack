package leetcode.dp.lc_3122_minimum_number_of_operations_to_satisfy_conditions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3122_MinimumNumberOfOperationsToSatisfyConditions}.
 * Problem: Minimum Number of Operations to Satisfy Conditions - https://leetcode.com/problems/minimum-number-of-operations-to-satisfy-conditions/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3122_MinimumNumberOfOperationsToSatisfyConditionsTest {

    private final Solution3122_MinimumNumberOfOperationsToSatisfyConditions solution = new Solution3122_MinimumNumberOfOperationsToSatisfyConditions();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,0,2],[1,0,2]]
        // Output: 0
        int[][] grid = new int[][]{{1, 0, 2}, {1, 0, 2}};
        int expected = 0;

        int actual = solution.minimumOperations(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,1,1],[0,0,0]]
        // Output: 3
        int[][] grid = new int[][]{{1, 1, 1}, {0, 0, 0}};
        int expected = 3;

        int actual = solution.minimumOperations(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1],[2],[3]]
        // Output: 2
        int[][] grid = new int[][]{{1}, {2}, {3}};
        int expected = 2;

        int actual = solution.minimumOperations(grid);

        assertEquals(expected, actual);
    }
}
