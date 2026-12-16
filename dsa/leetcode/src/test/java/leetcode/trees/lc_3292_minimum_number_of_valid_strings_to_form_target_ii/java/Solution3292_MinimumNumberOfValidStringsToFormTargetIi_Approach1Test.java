package leetcode.trees.lc_3292_minimum_number_of_valid_strings_to_form_target_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach1}.
 * Problem: Minimum Number of Valid Strings to Form Target II - https://leetcode.com/problems/minimum-number-of-valid-strings-to-form-target-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach1Test {

    private final Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach1 solution = new Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["abc","aaaaa","bcdef"], target = "aabcdabc"
        // Output: 3
        String[] words = new String[]{"abc", "aaaaa", "bcdef"};
        String target = "aabcdabc";
        int expected = 3;

        int actual = solution.minValidStrings(words, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["abababab","ab"], target = "ababaababa"
        // Output: 2
        String[] words = new String[]{"abababab", "ab"};
        String target = "ababaababa";
        int expected = 2;

        int actual = solution.minValidStrings(words, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words = ["abcdef"], target = "xyz"
        // Output: -1
        String[] words = new String[]{"abcdef"};
        String target = "xyz";
        int expected = -1;

        int actual = solution.minValidStrings(words, target);

        assertEquals(expected, actual);
    }
}
