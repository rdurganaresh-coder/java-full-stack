package leetcode.dp.lc_3557_find_maximum_number_of_non_intersecting_substrings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach1}.
 * Problem: Find Maximum Number of Non Intersecting Substrings - https://leetcode.com/problems/find-maximum-number-of-non-intersecting-substrings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach1Test {

    private final Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach1 solution = new Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "abcdeafdef"
        // Output: 2
        String s = "abcdeafdef";
        int expected = 2;

        int actual = solution.maxSubstrings(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "bcdaaaab"
        // Output: 1
        String s = "bcdaaaab";
        int expected = 1;

        int actual = solution.maxSubstrings(s);

        assertEquals(expected, actual);
    }
}
