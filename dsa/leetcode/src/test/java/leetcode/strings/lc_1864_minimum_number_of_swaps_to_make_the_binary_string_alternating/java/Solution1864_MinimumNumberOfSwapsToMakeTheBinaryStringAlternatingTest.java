package leetcode.strings.lc_1864_minimum_number_of_swaps_to_make_the_binary_string_alternating.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1864_MinimumNumberOfSwapsToMakeTheBinaryStringAlternating}.
 * Problem: Minimum Number of Swaps to Make the Binary String Alternating - https://leetcode.com/problems/minimum-number-of-swaps-to-make-the-binary-string-alternating/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1864_MinimumNumberOfSwapsToMakeTheBinaryStringAlternatingTest {

    private final Solution1864_MinimumNumberOfSwapsToMakeTheBinaryStringAlternating solution = new Solution1864_MinimumNumberOfSwapsToMakeTheBinaryStringAlternating();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "111000"
        // Output: 1
        String s = "111000";
        int expected = 1;

        int actual = solution.minSwaps(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "010"
        // Output: 0
        String s = "010";
        int expected = 0;

        int actual = solution.minSwaps(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "1110"
        // Output: -1
        String s = "1110";
        int expected = -1;

        int actual = solution.minSwaps(s);

        assertEquals(expected, actual);
    }
}
