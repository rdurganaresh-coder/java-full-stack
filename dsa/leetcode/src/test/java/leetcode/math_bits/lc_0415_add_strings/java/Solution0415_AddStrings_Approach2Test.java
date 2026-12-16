package leetcode.math_bits.lc_0415_add_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0415_AddStrings_Approach2}.
 * Problem: Add Strings - https://leetcode.com/problems/add-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0415_AddStrings_Approach2Test {

    private final Solution0415_AddStrings_Approach2 solution = new Solution0415_AddStrings_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num1 = "11", num2 = "123"
        // Output: "134"
        String num1 = "11";
        String num2 = "123";
        String expected = "134";

        String actual = solution.addStrings(num1, num2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num1 = "456", num2 = "77"
        // Output: "533"
        String num1 = "456";
        String num2 = "77";
        String expected = "533";

        String actual = solution.addStrings(num1, num2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num1 = "0", num2 = "0"
        // Output: "0"
        String num1 = "0";
        String num2 = "0";
        String expected = "0";

        String actual = solution.addStrings(num1, num2);

        assertEquals(expected, actual);
    }
}
