package leetcode.strings.lc_0791_custom_sort_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0791_CustomSortString_Approach2}.
 * Problem: Custom Sort String - https://leetcode.com/problems/custom-sort-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0791_CustomSortString_Approach2Test {

    private final Solution0791_CustomSortString_Approach2 solution = new Solution0791_CustomSortString_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  order = "cba", s = "abcd"
        // Output: "cbad"
        String order = "cba";
        String s = "abcd";
        String expected = "cbad";

        String actual = solution.customSortString(order, s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  order = "bcafg", s = "abcd"
        // Output: "bcad"
        String order = "bcafg";
        String s = "abcd";
        String expected = "bcad";

        String actual = solution.customSortString(order, s);

        assertEquals(expected, actual);
    }
}
