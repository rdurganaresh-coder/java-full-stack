package leetcode.binary_search.lc_1802_maximum_value_at_a_given_index_in_a_bounded_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach1}.
 * Problem: Maximum Value at a Given Index in a Bounded Array - https://leetcode.com/problems/maximum-value-at-a-given-index-in-a-bounded-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach1Test {

    private final Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach1 solution = new Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, index = 2,  maxSum = 6
        // Output: 2
        int n = 4;
        int index = 2;
        int maxSum = 6;
        int expected = 2;

        int actual = solution.maxValue(n, index, maxSum);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 6, index = 1,  maxSum = 10
        // Output: 3
        int n = 6;
        int index = 1;
        int maxSum = 10;
        int expected = 3;

        int actual = solution.maxValue(n, index, maxSum);

        assertEquals(expected, actual);
    }
}
