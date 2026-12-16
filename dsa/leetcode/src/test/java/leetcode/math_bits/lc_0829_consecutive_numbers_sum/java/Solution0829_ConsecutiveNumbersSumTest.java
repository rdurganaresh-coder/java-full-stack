package leetcode.math_bits.lc_0829_consecutive_numbers_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0829_ConsecutiveNumbersSum}.
 * Problem: Consecutive Numbers Sum - https://leetcode.com/problems/consecutive-numbers-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0829_ConsecutiveNumbersSumTest {

    private final Solution0829_ConsecutiveNumbersSum solution = new Solution0829_ConsecutiveNumbersSum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5
        // Output: 2
        int n = 5;
        int expected = 2;

        int actual = solution.consecutiveNumbersSum(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 9
        // Output: 3
        int n = 9;
        int expected = 3;

        int actual = solution.consecutiveNumbersSum(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 15
        // Output: 4
        int n = 15;
        int expected = 4;

        int actual = solution.consecutiveNumbersSum(n);

        assertEquals(expected, actual);
    }
}
