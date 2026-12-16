package leetcode.math_bits.lc_0258_add_digits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0258_AddDigits_Approach3}.
 * Problem: Add Digits - https://leetcode.com/problems/add-digits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0258_AddDigits_Approach3Test {

    private final Solution0258_AddDigits_Approach3 solution = new Solution0258_AddDigits_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 38
        // Output: 2
        int num = 38;
        int expected = 2;

        int actual = solution.addDigits(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = 0
        // Output: 0
        int num = 0;
        int expected = 0;

        int actual = solution.addDigits(num);

        assertEquals(expected, actual);
    }
}
