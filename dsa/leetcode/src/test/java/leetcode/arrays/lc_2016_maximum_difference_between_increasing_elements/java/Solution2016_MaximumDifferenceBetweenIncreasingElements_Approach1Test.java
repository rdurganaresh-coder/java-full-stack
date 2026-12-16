package leetcode.arrays.lc_2016_maximum_difference_between_increasing_elements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach1}.
 * Problem: Maximum Difference Between Increasing Elements - https://leetcode.com/problems/maximum-difference-between-increasing-elements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach1Test {

    private final Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach1 solution = new Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [7,1,5,4]
        // Output: 4
        int[] nums = new int[]{7, 1, 5, 4};
        int expected = 4;

        int actual = solution.maximumDifference(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [9,4,3,2]
        // Output: -1
        int[] nums = new int[]{9, 4, 3, 2};
        int expected = -1;

        int actual = solution.maximumDifference(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,5,2,10]
        // Output: 9
        int[] nums = new int[]{1, 5, 2, 10};
        int expected = 9;

        int actual = solution.maximumDifference(nums);

        assertEquals(expected, actual);
    }
}
