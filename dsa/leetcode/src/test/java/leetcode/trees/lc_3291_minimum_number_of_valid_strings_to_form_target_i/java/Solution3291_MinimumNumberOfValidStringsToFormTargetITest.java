package leetcode.trees.lc_3291_minimum_number_of_valid_strings_to_form_target_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3291_MinimumNumberOfValidStringsToFormTargetI}.
 * Problem: Minimum Number of Valid Strings to Form Target I - https://leetcode.com/problems/minimum-number-of-valid-strings-to-form-target-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3291_MinimumNumberOfValidStringsToFormTargetITest {

    private final Solution3291_MinimumNumberOfValidStringsToFormTargetI solution = new Solution3291_MinimumNumberOfValidStringsToFormTargetI();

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
