package leetcode.two_pointers.lc_3194_minimum_average_of_smallest_and_largest_elements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach1}.
 * Problem: Minimum Average of Smallest and Largest Elements - https://leetcode.com/problems/minimum-average-of-smallest-and-largest-elements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach1Test {

    private final Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach1 solution = new Solution3194_MinimumAverageOfSmallestAndLargestElements_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [7,8,3,4,15,13,4,1]
        // Output: 5.5
        int[] nums = new int[]{7, 8, 3, 4, 15, 13, 4, 1};
        double expected = 5.5;

        double actual = solution.minimumAverage(nums);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,9,8,3,10,5]
        // Output: 5.5
        int[] nums = new int[]{1, 9, 8, 3, 10, 5};
        double expected = 5.5;

        double actual = solution.minimumAverage(nums);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3,7,8,9]
        // Output: 5.0
        int[] nums = new int[]{1, 2, 3, 7, 8, 9};
        double expected = 5.0;

        double actual = solution.minimumAverage(nums);

        assertEquals(expected, actual, 1e-5);
    }
}
