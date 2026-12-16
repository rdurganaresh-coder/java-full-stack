package leetcode.stacks_queues.lc_1003_check_if_word_is_valid_after_substitutions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach3}.
 * Problem: Check If Word Is Valid After Substitutions - https://leetcode.com/problems/check-if-word-is-valid-after-substitutions/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach3Test {

    private final Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach3 solution = new Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aabcbc"
        // Output: true
        String s = "aabcbc";
        boolean expected = true;

        boolean actual = solution.isValid(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcabcababcc"
        // Output: true
        String s = "abcabcababcc";
        boolean expected = true;

        boolean actual = solution.isValid(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "abccba"
        // Output: false
        String s = "abccba";
        boolean expected = false;

        boolean actual = solution.isValid(s);

        assertEquals(expected, actual);
    }
}
