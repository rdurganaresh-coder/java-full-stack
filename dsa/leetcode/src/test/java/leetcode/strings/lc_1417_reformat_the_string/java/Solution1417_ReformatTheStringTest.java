package leetcode.strings.lc_1417_reformat_the_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1417_ReformatTheString}.
 * Problem: Reformat The String - https://leetcode.com/problems/reformat-the-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1417_ReformatTheStringTest {

    private final Solution1417_ReformatTheString solution = new Solution1417_ReformatTheString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "a0b1c2"
        // Output: "0a1b2c"
        String s = "a0b1c2";
        String expected = "0a1b2c";

        String actual = solution.reformat(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "leetcode"
        // Output: ""
        String s = "leetcode";
        String expected = "";

        String actual = solution.reformat(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "1229857369"
        // Output: ""
        String s = "1229857369";
        String expected = "";

        String actual = solution.reformat(s);

        assertEquals(expected, actual);
    }
}
