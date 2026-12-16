package leetcode.binary_search.lc_0162_find_peak_element.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0162_FindPeakElement_Approach3}.
 * Problem: Find Peak Element - https://leetcode.com/problems/find-peak-element/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0162_FindPeakElement_Approach3Test {

    private final Solution0162_FindPeakElement_Approach3 solution = new Solution0162_FindPeakElement_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,1]
        // Output: 2
        int[] nums = new int[]{1, 2, 3, 1};
        int expected = 2;

        int actual = solution.findPeakElement(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,1,3,5,6,4]
        // Output: 5
        int[] nums = new int[]{1, 2, 1, 3, 5, 6, 4};
        int expected = 5;

        int actual = solution.findPeakElement(nums);

        assertEquals(expected, actual);
    }
}
