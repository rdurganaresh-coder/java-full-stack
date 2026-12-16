package leetcode.math_bits.lc_0043_multiply_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0043_MultiplyStrings_Approach3}.
 * Problem: Multiply Strings - https://leetcode.com/problems/multiply-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0043_MultiplyStrings_Approach3Test {

    private final Solution0043_MultiplyStrings_Approach3 solution = new Solution0043_MultiplyStrings_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num1 = "2", num2 = "3"
        // Output: "6"
        String num1 = "2";
        String num2 = "3";
        String expected = "6";

        String actual = solution.multiply(num1, num2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num1 = "123", num2 = "456"
        // Output: "56088"
        String num1 = "123";
        String num2 = "456";
        String expected = "56088";

        String actual = solution.multiply(num1, num2);

        assertEquals(expected, actual);
    }
}
