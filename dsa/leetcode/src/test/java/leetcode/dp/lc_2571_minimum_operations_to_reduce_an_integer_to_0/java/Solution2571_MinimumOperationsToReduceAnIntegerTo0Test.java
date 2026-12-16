package leetcode.dp.lc_2571_minimum_operations_to_reduce_an_integer_to_0.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2571_MinimumOperationsToReduceAnIntegerTo0}.
 * Problem: Minimum Operations to Reduce an Integer to 0 - https://leetcode.com/problems/minimum-operations-to-reduce-an-integer-to-0/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2571_MinimumOperationsToReduceAnIntegerTo0Test {

    private final Solution2571_MinimumOperationsToReduceAnIntegerTo0 solution = new Solution2571_MinimumOperationsToReduceAnIntegerTo0();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 39
        // Output: 3
        int n = 39;
        int expected = 3;

        int actual = solution.minOperations(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 54
        // Output: 3
        int n = 54;
        int expected = 3;

        int actual = solution.minOperations(n);

        assertEquals(expected, actual);
    }
}
