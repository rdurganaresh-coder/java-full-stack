package leetcode.math_bits.lc_1680_concatenation_of_consecutive_binary_numbers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach2}.
 * Problem: Concatenation of Consecutive Binary Numbers - https://leetcode.com/problems/concatenation-of-consecutive-binary-numbers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach2Test {

    private final Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach2 solution = new Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1
        // Output: 1
        int n = 1;
        int expected = 1;

        int actual = solution.concatenatedBinary(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3
        // Output: 27
        int n = 3;
        int expected = 27;

        int actual = solution.concatenatedBinary(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 12
        // Output: 505379714
        int n = 12;
        int expected = 505379714;

        int actual = solution.concatenatedBinary(n);

        assertEquals(expected, actual);
    }
}
