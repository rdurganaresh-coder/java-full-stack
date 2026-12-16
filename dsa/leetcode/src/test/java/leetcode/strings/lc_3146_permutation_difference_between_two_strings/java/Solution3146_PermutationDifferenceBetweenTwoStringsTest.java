package leetcode.strings.lc_3146_permutation_difference_between_two_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3146_PermutationDifferenceBetweenTwoStrings}.
 * Problem: Permutation Difference between Two Strings - https://leetcode.com/problems/permutation-difference-between-two-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3146_PermutationDifferenceBetweenTwoStringsTest {

    private final Solution3146_PermutationDifferenceBetweenTwoStrings solution = new Solution3146_PermutationDifferenceBetweenTwoStrings();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abc", t = "bac"
        // Output: 2
        String s = "abc";
        String t = "bac";
        int expected = 2;

        int actual = solution.findPermutationDifference(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcde", t = "edbac"
        // Output: 12
        String s = "abcde";
        String t = "edbac";
        int expected = 12;

        int actual = solution.findPermutationDifference(s, t);

        assertEquals(expected, actual);
    }
}
