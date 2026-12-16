package leetcode.strings.lc_1540_can_convert_string_in_k_moves.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1540_CanConvertStringInKMoves_Approach1}.
 * Problem: Can Convert String in K Moves - https://leetcode.com/problems/can-convert-string-in-k-moves/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1540_CanConvertStringInKMoves_Approach1Test {

    private final Solution1540_CanConvertStringInKMoves_Approach1 solution = new Solution1540_CanConvertStringInKMoves_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "input", t = "ouput", k = 9
        // Output: true
        String s = "input";
        String t = "ouput";
        int k = 9;
        boolean expected = true;

        boolean actual = solution.canConvertString(s, t, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abc", t = "bcd", k = 10
        // Output: false
        String s = "abc";
        String t = "bcd";
        int k = 10;
        boolean expected = false;

        boolean actual = solution.canConvertString(s, t, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "aab", t = "bbb", k = 27
        // Output: true
        String s = "aab";
        String t = "bbb";
        int k = 27;
        boolean expected = true;

        boolean actual = solution.canConvertString(s, t, k);

        assertEquals(expected, actual);
    }
}
