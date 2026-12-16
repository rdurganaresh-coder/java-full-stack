package leetcode.arrays.lc_3423_maximum_difference_between_adjacent_elements_in_a_circular_arr.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach3}.
 * Problem: Maximum Difference Between Adjacent Elements in a Circular Array - https://leetcode.com/problems/maximum-difference-between-adjacent-elements-in-a-circular-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach3Test {

    private final Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach3 solution = new Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,4]
        // Output: 3
        int[] nums = new int[]{1, 2, 4};
        int expected = 3;

        int actual = solution.maxAdjacentDistance(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-5,-10,-5]
        // Output: 5
        int[] nums = new int[]{-5, -10, -5};
        int expected = 5;

        int actual = solution.maxAdjacentDistance(nums);

        assertEquals(expected, actual);
    }
}
