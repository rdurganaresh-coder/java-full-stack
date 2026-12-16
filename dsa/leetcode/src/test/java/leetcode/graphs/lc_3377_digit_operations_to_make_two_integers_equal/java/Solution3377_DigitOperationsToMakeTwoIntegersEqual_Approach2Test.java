package leetcode.graphs.lc_3377_digit_operations_to_make_two_integers_equal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach2}.
 * Problem: Digit Operations to Make Two Integers Equal - https://leetcode.com/problems/digit-operations-to-make-two-integers-equal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach2Test {

    private final Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach2 solution = new Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 10, m = 12
        // Output: 85
        int n = 10;
        int m = 12;
        int expected = 85;

        int actual = solution.minOperations(n, m);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, m = 8
        // Output: -1
        int n = 4;
        int m = 8;
        int expected = -1;

        int actual = solution.minOperations(n, m);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 6, m = 2
        // Output: -1
        int n = 6;
        int m = 2;
        int expected = -1;

        int actual = solution.minOperations(n, m);

        assertEquals(expected, actual);
    }
}
