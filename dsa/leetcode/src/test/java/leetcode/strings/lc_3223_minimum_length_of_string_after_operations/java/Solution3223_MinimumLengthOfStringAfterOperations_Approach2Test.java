package leetcode.strings.lc_3223_minimum_length_of_string_after_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3223_MinimumLengthOfStringAfterOperations_Approach2}.
 * Problem: Minimum Length of String After Operations - https://leetcode.com/problems/minimum-length-of-string-after-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3223_MinimumLengthOfStringAfterOperations_Approach2Test {

    private final Solution3223_MinimumLengthOfStringAfterOperations_Approach2 solution = new Solution3223_MinimumLengthOfStringAfterOperations_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abaacbcbb"
        // Output: 5
        String s = "abaacbcbb";
        int expected = 5;

        int actual = solution.minimumLength(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aa"
        // Output: 2
        String s = "aa";
        int expected = 2;

        int actual = solution.minimumLength(s);

        assertEquals(expected, actual);
    }
}
