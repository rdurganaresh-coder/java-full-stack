package leetcode.strings.lc_2027_minimum_moves_to_convert_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2027_MinimumMovesToConvertString_Approach1}.
 * Problem: Minimum Moves to Convert String - https://leetcode.com/problems/minimum-moves-to-convert-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2027_MinimumMovesToConvertString_Approach1Test {

    private final Solution2027_MinimumMovesToConvertString_Approach1 solution = new Solution2027_MinimumMovesToConvertString_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "XXX"
        // Output: 1
        String s = "XXX";
        int expected = 1;

        int actual = solution.minimumMoves(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "XXOX"
        // Output: 2
        String s = "XXOX";
        int expected = 2;

        int actual = solution.minimumMoves(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "OOOO"
        // Output: 0
        String s = "OOOO";
        int expected = 0;

        int actual = solution.minimumMoves(s);

        assertEquals(expected, actual);
    }
}
