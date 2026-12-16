package leetcode.stacks_queues.lc_0844_backspace_string_compare.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0844_BackspaceStringCompare_Approach3}.
 * Problem: Backspace String Compare - https://leetcode.com/problems/backspace-string-compare/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0844_BackspaceStringCompare_Approach3Test {

    private final Solution0844_BackspaceStringCompare_Approach3 solution = new Solution0844_BackspaceStringCompare_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "ab#c", t = "ad#c"
        // Output: true
        String s = "ab#c";
        String t = "ad#c";
        boolean expected = true;

        boolean actual = solution.backspaceCompare(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "ab##", t = "c#d#"
        // Output: true
        String s = "ab##";
        String t = "c#d#";
        boolean expected = true;

        boolean actual = solution.backspaceCompare(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "a#c", t = "b"
        // Output: false
        String s = "a#c";
        String t = "b";
        boolean expected = false;

        boolean actual = solution.backspaceCompare(s, t);

        assertEquals(expected, actual);
    }
}
