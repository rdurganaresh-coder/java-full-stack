package leetcode.math_bits.lc_1551_minimum_operations_to_make_array_equal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1551_MinimumOperationsToMakeArrayEqual}.
 * Problem: Minimum Operations to Make Array Equal - https://leetcode.com/problems/minimum-operations-to-make-array-equal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1551_MinimumOperationsToMakeArrayEqualTest {

    private final Solution1551_MinimumOperationsToMakeArrayEqual solution = new Solution1551_MinimumOperationsToMakeArrayEqual();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3
        // Output: 2
        int n = 3;
        int expected = 2;

        int actual = solution.minOperations(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 6
        // Output: 9
        int n = 6;
        int expected = 9;

        int actual = solution.minOperations(n);

        assertEquals(expected, actual);
    }
}
