package leetcode.dp.lc_2645_minimum_additions_to_make_valid_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2645_MinimumAdditionsToMakeValidString}.
 * Problem: Minimum Additions to Make Valid String - https://leetcode.com/problems/minimum-additions-to-make-valid-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2645_MinimumAdditionsToMakeValidStringTest {

    private final Solution2645_MinimumAdditionsToMakeValidString solution = new Solution2645_MinimumAdditionsToMakeValidString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "b"
        // Output: 2
        String word = "b";
        int expected = 2;

        int actual = solution.addMinimum(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "aaa"
        // Output: 6
        String word = "aaa";
        int expected = 6;

        int actual = solution.addMinimum(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word = "abc"
        // Output: 0
        String word = "abc";
        int expected = 0;

        int actual = solution.addMinimum(word);

        assertEquals(expected, actual);
    }
}
