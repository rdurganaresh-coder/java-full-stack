package leetcode.strings.lc_2053_kth_distinct_string_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2053_KthDistinctStringInAnArray_Approach2}.
 * Problem: Kth Distinct String in an Array - https://leetcode.com/problems/kth-distinct-string-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2053_KthDistinctStringInAnArray_Approach2Test {

    private final Solution2053_KthDistinctStringInAnArray_Approach2 solution = new Solution2053_KthDistinctStringInAnArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = ["d","b","c","b","c","a"], k = 2
        // Output: "a"
        String[] arr = new String[]{"d", "b", "c", "b", "c", "a"};
        int k = 2;
        String expected = "a";

        String actual = solution.kthDistinct(arr, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = ["aaa","aa","a"], k = 1
        // Output: "aaa"
        String[] arr = new String[]{"aaa", "aa", "a"};
        int k = 1;
        String expected = "aaa";

        String actual = solution.kthDistinct(arr, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = ["a","b","a"], k = 3
        // Output: ""
        String[] arr = new String[]{"a", "b", "a"};
        int k = 3;
        String expected = "";

        String actual = solution.kthDistinct(arr, k);

        assertEquals(expected, actual);
    }
}
