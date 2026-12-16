package leetcode.strings.lc_1347_minimum_number_of_steps_to_make_two_strings_anagram.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1347_MinimumNumberOfStepsToMakeTwoStringsAnagram_Approach1}.
 * Problem: Minimum Number of Steps to Make Two Strings Anagram - https://leetcode.com/problems/minimum-number-of-steps-to-make-two-strings-anagram/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1347_MinimumNumberOfStepsToMakeTwoStringsAnagram_Approach1Test {

    private final Solution1347_MinimumNumberOfStepsToMakeTwoStringsAnagram_Approach1 solution = new Solution1347_MinimumNumberOfStepsToMakeTwoStringsAnagram_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "bab", t = "aba"
        // Output: 1
        String s = "bab";
        String t = "aba";
        int expected = 1;

        int actual = solution.minSteps(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "leetcode", t = "practice"
        // Output: 5
        String s = "leetcode";
        String t = "practice";
        int expected = 5;

        int actual = solution.minSteps(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "anagram", t = "mangaar"
        // Output: 0
        String s = "anagram";
        String t = "mangaar";
        int expected = 0;

        int actual = solution.minSteps(s, t);

        assertEquals(expected, actual);
    }
}
