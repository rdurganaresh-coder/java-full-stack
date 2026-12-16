package leetcode.strings.lc_0796_rotate_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0796_RotateString_Approach2}.
 * Problem: Rotate String - https://leetcode.com/problems/rotate-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0796_RotateString_Approach2Test {

    private final Solution0796_RotateString_Approach2 solution = new Solution0796_RotateString_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcde", goal = "cdeab"
        // Output: true
        String s = "abcde";
        String goal = "cdeab";
        boolean expected = true;

        boolean actual = solution.rotateString(s, goal);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcde", goal = "abced"
        // Output: false
        String s = "abcde";
        String goal = "abced";
        boolean expected = false;

        boolean actual = solution.rotateString(s, goal);

        assertEquals(expected, actual);
    }
}
