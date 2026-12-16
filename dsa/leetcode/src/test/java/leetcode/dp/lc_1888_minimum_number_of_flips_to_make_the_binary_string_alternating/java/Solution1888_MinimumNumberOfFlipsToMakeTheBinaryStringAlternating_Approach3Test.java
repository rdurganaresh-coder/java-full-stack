package leetcode.dp.lc_1888_minimum_number_of_flips_to_make_the_binary_string_alternating.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3}.
 * Problem: Minimum Number of Flips to Make the Binary String Alternating - https://leetcode.com/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3Test {

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "111000"
        // Output: 2
        String s = "111000";
        int expected = 2;

        int actual = Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3.minFlips(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "010"
        // Output: 0
        String s = "010";
        int expected = 0;

        int actual = Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3.minFlips(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "1110"
        // Output: 1
        String s = "1110";
        int expected = 1;

        int actual = Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3.minFlips(s);

        assertEquals(expected, actual);
    }
}
