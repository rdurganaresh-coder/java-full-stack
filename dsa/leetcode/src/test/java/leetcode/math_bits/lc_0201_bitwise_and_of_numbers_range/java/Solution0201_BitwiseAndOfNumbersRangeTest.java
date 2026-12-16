package leetcode.math_bits.lc_0201_bitwise_and_of_numbers_range.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0201_BitwiseAndOfNumbersRange}.
 * Problem: Bitwise AND of Numbers Range - https://leetcode.com/problems/bitwise-and-of-numbers-range/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0201_BitwiseAndOfNumbersRangeTest {

    private final Solution0201_BitwiseAndOfNumbersRange solution = new Solution0201_BitwiseAndOfNumbersRange();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  left = 5, right = 7
        // Output: 4
        int left = 5;
        int right = 7;
        int expected = 4;

        int actual = solution.rangeBitwiseAnd(left, right);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  left = 0, right = 0
        // Output: 0
        int left = 0;
        int right = 0;
        int expected = 0;

        int actual = solution.rangeBitwiseAnd(left, right);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  left = 1, right = 2147483647
        // Output: 0
        int left = 1;
        int right = 2147483647;
        int expected = 0;

        int actual = solution.rangeBitwiseAnd(left, right);

        assertEquals(expected, actual);
    }
}
