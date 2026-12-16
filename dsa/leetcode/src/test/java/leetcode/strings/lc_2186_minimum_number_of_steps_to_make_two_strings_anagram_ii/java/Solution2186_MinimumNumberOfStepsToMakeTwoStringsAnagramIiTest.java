package leetcode.strings.lc_2186_minimum_number_of_steps_to_make_two_strings_anagram_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2186_MinimumNumberOfStepsToMakeTwoStringsAnagramIi}.
 * Problem: Minimum Number of Steps to Make Two Strings Anagram II - https://leetcode.com/problems/minimum-number-of-steps-to-make-two-strings-anagram-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2186_MinimumNumberOfStepsToMakeTwoStringsAnagramIiTest {

    private final Solution2186_MinimumNumberOfStepsToMakeTwoStringsAnagramIi solution = new Solution2186_MinimumNumberOfStepsToMakeTwoStringsAnagramIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "leetcode", t = "coats"
        // Output: 7
        String s = "leetcode";
        String t = "coats";
        int expected = 7;

        int actual = solution.minSteps(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "night", t = "thing"
        // Output: 0
        String s = "night";
        String t = "thing";
        int expected = 0;

        int actual = solution.minSteps(s, t);

        assertEquals(expected, actual);
    }
}
