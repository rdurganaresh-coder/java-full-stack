package leetcode.strings.lc_1585_check_if_string_is_transformable_with_substring_sort_operation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations}.
 * Problem: Check If String Is Transformable With Substring Sort Operations - https://leetcode.com/problems/check-if-string-is-transformable-with-substring-sort-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1585_CheckIfStringIsTransformableWithSubstringSortOperationsTest {

    private final Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations solution = new Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "84532", t = "34852"
        // Output: true
        String s = "84532";
        String t = "34852";
        boolean expected = true;

        boolean actual = solution.isTransformable(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "34521", t = "23415"
        // Output: true
        String s = "34521";
        String t = "23415";
        boolean expected = true;

        boolean actual = solution.isTransformable(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "12345", t = "12435"
        // Output: false
        String s = "12345";
        String t = "12435";
        boolean expected = false;

        boolean actual = solution.isTransformable(s, t);

        assertEquals(expected, actual);
    }
}
