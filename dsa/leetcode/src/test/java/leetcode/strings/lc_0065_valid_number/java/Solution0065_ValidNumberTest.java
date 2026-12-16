package leetcode.strings.lc_0065_valid_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0065_ValidNumber}.
 * Problem: Valid Number - https://leetcode.com/problems/valid-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0065_ValidNumberTest {

    private final Solution0065_ValidNumber solution = new Solution0065_ValidNumber();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "0"
        // Output: true
        String s = "0";
        boolean expected = true;

        boolean actual = solution.isNumber(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "e"
        // Output: false
        String s = "e";
        boolean expected = false;

        boolean actual = solution.isNumber(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "."
        // Output: false
        String s = ".";
        boolean expected = false;

        boolean actual = solution.isNumber(s);

        assertEquals(expected, actual);
    }
}
