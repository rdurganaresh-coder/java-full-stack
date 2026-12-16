package leetcode.math_bits.lc_1830_minimum_number_of_operations_to_make_string_sorted.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1830_MinimumNumberOfOperationsToMakeStringSorted}.
 * Problem: Minimum Number of Operations to Make String Sorted - https://leetcode.com/problems/minimum-number-of-operations-to-make-string-sorted/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1830_MinimumNumberOfOperationsToMakeStringSortedTest {

    private final Solution1830_MinimumNumberOfOperationsToMakeStringSorted solution = new Solution1830_MinimumNumberOfOperationsToMakeStringSorted();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "cba"
        // Output: 5
        String s = "cba";
        int expected = 5;

        int actual = solution.makeStringSorted(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aabaa"
        // Output: 2
        String s = "aabaa";
        int expected = 2;

        int actual = solution.makeStringSorted(s);

        assertEquals(expected, actual);
    }
}
