package leetcode.strings.lc_3330_find_the_original_typed_string_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3330_FindTheOriginalTypedStringI_Approach2}.
 * Problem: Find the Original Typed String I - https://leetcode.com/problems/find-the-original-typed-string-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3330_FindTheOriginalTypedStringI_Approach2Test {

    private final Solution3330_FindTheOriginalTypedStringI_Approach2 solution = new Solution3330_FindTheOriginalTypedStringI_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "abbcccc"
        // Output: 5
        String word = "abbcccc";
        int expected = 5;

        int actual = solution.possibleStringCount(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "abcd"
        // Output: 1
        String word = "abcd";
        int expected = 1;

        int actual = solution.possibleStringCount(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word = "aaaa"
        // Output: 4
        String word = "aaaa";
        int expected = 4;

        int actual = solution.possibleStringCount(word);

        assertEquals(expected, actual);
    }
}
