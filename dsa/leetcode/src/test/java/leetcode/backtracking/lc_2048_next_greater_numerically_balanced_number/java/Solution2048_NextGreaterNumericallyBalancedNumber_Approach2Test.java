package leetcode.backtracking.lc_2048_next_greater_numerically_balanced_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2048_NextGreaterNumericallyBalancedNumber_Approach2}.
 * Problem: Next Greater Numerically Balanced Number - https://leetcode.com/problems/next-greater-numerically-balanced-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2048_NextGreaterNumericallyBalancedNumber_Approach2Test {

    private final Solution2048_NextGreaterNumericallyBalancedNumber_Approach2 solution = new Solution2048_NextGreaterNumericallyBalancedNumber_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1
        // Output: 22
        int n = 1;
        int expected = 22;

        int actual = solution.nextBeautifulNumber(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1000
        // Output: 1333
        int n = 1000;
        int expected = 1333;

        int actual = solution.nextBeautifulNumber(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 3000
        // Output: 3133
        int n = 3000;
        int expected = 3133;

        int actual = solution.nextBeautifulNumber(n);

        assertEquals(expected, actual);
    }
}
