package leetcode.stacks_queues.lc_0084_largest_rectangle_in_histogram.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0084_LargestRectangleInHistogram_Approach2}.
 * Problem: Largest Rectangle in Histogram - https://leetcode.com/problems/largest-rectangle-in-histogram/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0084_LargestRectangleInHistogram_Approach2Test {

    private final Solution0084_LargestRectangleInHistogram_Approach2 solution = new Solution0084_LargestRectangleInHistogram_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  heights = [2,1,5,6,2,3]
        // Output: 10
        int[] heights = new int[]{2, 1, 5, 6, 2, 3};
        int expected = 10;

        int actual = solution.largestRectangleArea(heights);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  heights = [2,4]
        // Output: 4
        int[] heights = new int[]{2, 4};
        int expected = 4;

        int actual = solution.largestRectangleArea(heights);

        assertEquals(expected, actual);
    }
}
