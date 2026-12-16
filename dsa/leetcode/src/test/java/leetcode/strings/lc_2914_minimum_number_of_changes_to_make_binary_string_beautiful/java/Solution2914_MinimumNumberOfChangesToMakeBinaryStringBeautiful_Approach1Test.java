package leetcode.strings.lc_2914_minimum_number_of_changes_to_make_binary_string_beautiful.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach1}.
 * Problem: Minimum Number of Changes to Make Binary String Beautiful - https://leetcode.com/problems/minimum-number-of-changes-to-make-binary-string-beautiful/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach1Test {

    private final Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach1 solution = new Solution2914_MinimumNumberOfChangesToMakeBinaryStringBeautiful_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "1001"
        // Output: 2
        String s = "1001";
        int expected = 2;

        int actual = solution.minChanges(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "10"
        // Output: 1
        String s = "10";
        int expected = 1;

        int actual = solution.minChanges(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "0000"
        // Output: 0
        String s = "0000";
        int expected = 0;

        int actual = solution.minChanges(s);

        assertEquals(expected, actual);
    }
}
