package leetcode.math_bits.lc_3495_minimum_operations_to_make_array_elements_zero.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach2}.
 * Problem: Minimum Operations to Make Array Elements Zero - https://leetcode.com/problems/minimum-operations-to-make-array-elements-zero/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach2Test {

    private final Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach2 solution = new Solution3495_MinimumOperationsToMakeArrayElementsZero_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  queries = [[1,2],[2,4]]
        // Output: 3
        int[][] queries = new int[][]{{1, 2}, {2, 4}};
        long expected = 3L;

        long actual = solution.minOperations(queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  queries = [[2,6]]
        // Output: 4
        int[][] queries = new int[][]{{2, 6}};
        long expected = 4L;

        long actual = solution.minOperations(queries);

        assertEquals(expected, actual);
    }
}
