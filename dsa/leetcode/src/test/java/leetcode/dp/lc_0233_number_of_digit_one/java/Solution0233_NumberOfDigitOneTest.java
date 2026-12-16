package leetcode.dp.lc_0233_number_of_digit_one.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0233_NumberOfDigitOne}.
 * Problem: Number of Digit One - https://leetcode.com/problems/number-of-digit-one/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0233_NumberOfDigitOneTest {

    private final Solution0233_NumberOfDigitOne solution = new Solution0233_NumberOfDigitOne();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 13
        // Output: 6
        int n = 13;
        int expected = 6;

        int actual = solution.countDigitOne(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 0
        // Output: 0
        int n = 0;
        int expected = 0;

        int actual = solution.countDigitOne(n);

        assertEquals(expected, actual);
    }
}
