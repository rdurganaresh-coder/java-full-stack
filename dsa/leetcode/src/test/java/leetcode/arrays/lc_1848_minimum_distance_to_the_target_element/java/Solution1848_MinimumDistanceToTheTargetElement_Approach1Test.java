package leetcode.arrays.lc_1848_minimum_distance_to_the_target_element.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1848_MinimumDistanceToTheTargetElement_Approach1}.
 * Problem: Minimum Distance to the Target Element - https://leetcode.com/problems/minimum-distance-to-the-target-element/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1848_MinimumDistanceToTheTargetElement_Approach1Test {

    private final Solution1848_MinimumDistanceToTheTargetElement_Approach1 solution = new Solution1848_MinimumDistanceToTheTargetElement_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,5], target = 5, start = 3
        // Output: 1
        int[] nums = new int[]{1, 2, 3, 4, 5};
        int target = 5;
        int start = 3;
        int expected = 1;

        int actual = solution.getMinDistance(nums, target, start);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1], target = 1, start = 0
        // Output: 0
        int[] nums = new int[]{1};
        int target = 1;
        int start = 0;
        int expected = 0;

        int actual = solution.getMinDistance(nums, target, start);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,1,1,1,1,1,1,1,1,1], target = 1, start = 0
        // Output: 0
        int[] nums = new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1};
        int target = 1;
        int start = 0;
        int expected = 0;

        int actual = solution.getMinDistance(nums, target, start);

        assertEquals(expected, actual);
    }
}
