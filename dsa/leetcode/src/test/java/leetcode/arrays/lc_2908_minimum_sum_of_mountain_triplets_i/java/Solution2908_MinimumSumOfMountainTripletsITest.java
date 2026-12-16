package leetcode.arrays.lc_2908_minimum_sum_of_mountain_triplets_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2908_MinimumSumOfMountainTripletsI}.
 * Problem: Minimum Sum of Mountain Triplets I - https://leetcode.com/problems/minimum-sum-of-mountain-triplets-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2908_MinimumSumOfMountainTripletsITest {

    private final Solution2908_MinimumSumOfMountainTripletsI solution = new Solution2908_MinimumSumOfMountainTripletsI();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [8,6,1,5,3]
        // Output: 9
        int[] nums = new int[]{8, 6, 1, 5, 3};
        int expected = 9;

        int actual = solution.minimumSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,4,8,7,10,2]
        // Output: 13
        int[] nums = new int[]{5, 4, 8, 7, 10, 2};
        int expected = 13;

        int actual = solution.minimumSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [6,5,4,3,4,5]
        // Output: -1
        int[] nums = new int[]{6, 5, 4, 3, 4, 5};
        int expected = -1;

        int actual = solution.minimumSum(nums);

        assertEquals(expected, actual);
    }
}
