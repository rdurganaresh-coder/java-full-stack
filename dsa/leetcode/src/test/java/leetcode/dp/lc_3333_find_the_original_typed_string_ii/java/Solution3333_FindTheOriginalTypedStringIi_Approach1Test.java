package leetcode.dp.lc_3333_find_the_original_typed_string_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3333_FindTheOriginalTypedStringIi_Approach1}.
 * Problem: Find the Original Typed String II - https://leetcode.com/problems/find-the-original-typed-string-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3333_FindTheOriginalTypedStringIi_Approach1Test {

    private final Solution3333_FindTheOriginalTypedStringIi_Approach1 solution = new Solution3333_FindTheOriginalTypedStringIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "aabbccdd", k = 7
        // Output: 5
        String word = "aabbccdd";
        int k = 7;
        int expected = 5;

        int actual = solution.possibleStringCount(word, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "aabbccdd", k = 8
        // Output: 1
        String word = "aabbccdd";
        int k = 8;
        int expected = 1;

        int actual = solution.possibleStringCount(word, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word = "aaabbb", k = 3
        // Output: 8
        String word = "aaabbb";
        int k = 3;
        int expected = 8;

        int actual = solution.possibleStringCount(word, k);

        assertEquals(expected, actual);
    }
}
