package leetcode.backtracking.lc_1849_splitting_a_string_into_descending_consecutive_values.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1849_SplittingAStringIntoDescendingConsecutiveValues}.
 * Problem: Splitting a String Into Descending Consecutive Values - https://leetcode.com/problems/splitting-a-string-into-descending-consecutive-values/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1849_SplittingAStringIntoDescendingConsecutiveValuesTest {

    private final Solution1849_SplittingAStringIntoDescendingConsecutiveValues solution = new Solution1849_SplittingAStringIntoDescendingConsecutiveValues();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "1234"
        // Output: false
        String s = "1234";
        boolean expected = false;

        boolean actual = solution.splitString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "050043"
        // Output: true
        String s = "050043";
        boolean expected = true;

        boolean actual = solution.splitString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "9080701"
        // Output: false
        String s = "9080701";
        boolean expected = false;

        boolean actual = solution.splitString(s);

        assertEquals(expected, actual);
    }
}
