package leetcode.math_bits.lc_0012_integer_to_roman.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0012_IntegerToRoman_Approach2}.
 * Problem: Integer to Roman - https://leetcode.com/problems/integer-to-roman/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0012_IntegerToRoman_Approach2Test {

    private final Solution0012_IntegerToRoman_Approach2 solution = new Solution0012_IntegerToRoman_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 3749
        // Output: "MMMDCCXLIX"
        int num = 3749;
        String expected = "MMMDCCXLIX";

        String actual = solution.intToRoman(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = 58
        // Output: "LVIII"
        int num = 58;
        String expected = "LVIII";

        String actual = solution.intToRoman(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num = 1994
        // Output: "MCMXCIV"
        int num = 1994;
        String expected = "MCMXCIV";

        String actual = solution.intToRoman(num);

        assertEquals(expected, actual);
    }
}
