package leetcode.strings.lc_2207_maximize_number_of_subsequences_in_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2207_MaximizeNumberOfSubsequencesInAString}.
 * Problem: Maximize Number of Subsequences in a String - https://leetcode.com/problems/maximize-number-of-subsequences-in-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2207_MaximizeNumberOfSubsequencesInAStringTest {

    private final Solution2207_MaximizeNumberOfSubsequencesInAString solution = new Solution2207_MaximizeNumberOfSubsequencesInAString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  text = "abdcdbc", pattern = "ac"
        // Output: 4
        String text = "abdcdbc";
        String pattern = "ac";
        long expected = 4L;

        long actual = solution.maximumSubsequenceCount(text, pattern);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  text = "aabb", pattern = "ab"
        // Output: 6
        String text = "aabb";
        String pattern = "ab";
        long expected = 6L;

        long actual = solution.maximumSubsequenceCount(text, pattern);

        assertEquals(expected, actual);
    }
}
