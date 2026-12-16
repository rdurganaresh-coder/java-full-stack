package leetcode.arrays.lc_1509_minimum_difference_between_largest_and_smallest_value_in_three.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach1}.
 * Problem: Minimum Difference Between Largest and Smallest Value in Three Moves - https://leetcode.com/problems/minimum-difference-between-largest-and-smallest-value-in-three-moves/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach1Test {

    private final Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach1 solution = new Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [5,3,2,4]
        // Output: 0
        int[] nums = new int[]{5, 3, 2, 4};
        int expected = 0;

        int actual = solution.minDifference(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,5,0,10,14]
        // Output: 1
        int[] nums = new int[]{1, 5, 0, 10, 14};
        int expected = 1;

        int actual = solution.minDifference(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3,100,20]
        // Output: 0
        int[] nums = new int[]{3, 100, 20};
        int expected = 0;

        int actual = solution.minDifference(nums);

        assertEquals(expected, actual);
    }
}
