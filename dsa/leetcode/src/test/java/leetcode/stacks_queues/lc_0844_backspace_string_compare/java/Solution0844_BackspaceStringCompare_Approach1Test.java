package leetcode.stacks_queues.lc_0844_backspace_string_compare.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0844_BackspaceStringCompare_Approach1}.
 * Problem: Backspace String Compare - https://leetcode.com/problems/backspace-string-compare/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0844_BackspaceStringCompare_Approach1Test {

    private final Solution0844_BackspaceStringCompare_Approach1 solution = new Solution0844_BackspaceStringCompare_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "ab#c", t = "ad#c"
        // Output: true
        String S = "ab#c";
        String T = "ad#c";
        boolean expected = true;

        boolean actual = solution.backspaceCompare(S, T);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "ab##", t = "c#d#"
        // Output: true
        String S = "ab##";
        String T = "c#d#";
        boolean expected = true;

        boolean actual = solution.backspaceCompare(S, T);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "a#c", t = "b"
        // Output: false
        String S = "a#c";
        String T = "b";
        boolean expected = false;

        boolean actual = solution.backspaceCompare(S, T);

        assertEquals(expected, actual);
    }
}
