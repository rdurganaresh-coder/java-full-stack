package leetcode.binary_search.lc_3357_minimize_the_maximum_adjacent_element_difference.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3357_MinimizeTheMaximumAdjacentElementDifference}.
 * Problem: Minimize the Maximum Adjacent Element Difference - https://leetcode.com/problems/minimize-the-maximum-adjacent-element-difference/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3357_MinimizeTheMaximumAdjacentElementDifferenceTest {

    private final Solution3357_MinimizeTheMaximumAdjacentElementDifference solution = new Solution3357_MinimizeTheMaximumAdjacentElementDifference();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,-1,10,8]
        // Output: 4
        int[] nums = new int[]{1, 2, -1, 10, 8};
        int expected = 4;

        int actual = solution.minDifference(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-1,-1,-1]
        // Output: 0
        int[] nums = new int[]{-1, -1, -1};
        int expected = 0;

        int actual = solution.minDifference(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [-1,10,-1,8]
        // Output: 1
        int[] nums = new int[]{-1, 10, -1, 8};
        int expected = 1;

        int actual = solution.minDifference(nums);

        assertEquals(expected, actual);
    }
}
