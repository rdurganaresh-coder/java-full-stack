package leetcode.math_bits.lc_2749_minimum_operations_to_make_the_integer_zero.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach1}.
 * Problem: Minimum Operations to Make the Integer Zero - https://leetcode.com/problems/minimum-operations-to-make-the-integer-zero/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach1Test {

    private final Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach1 solution = new Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num1 = 3, num2 = -2
        // Output: 3
        int num1 = 3;
        int num2 = -2;
        int expected = 3;

        int actual = solution.makeTheIntegerZero(num1, num2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num1 = 5, num2 = 7
        // Output: -1
        int num1 = 5;
        int num2 = 7;
        int expected = -1;

        int actual = solution.makeTheIntegerZero(num1, num2);

        assertEquals(expected, actual);
    }
}
