package leetcode.arrays.lc_2733_neither_minimum_nor_maximum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2733_NeitherMinimumNorMaximum}.
 * Problem: Neither Minimum nor Maximum - https://leetcode.com/problems/neither-minimum-nor-maximum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2733_NeitherMinimumNorMaximumTest {

    private final Solution2733_NeitherMinimumNorMaximum solution = new Solution2733_NeitherMinimumNorMaximum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,2,1,4]
        // Output: 2
        int[] nums = new int[]{3, 2, 1, 4};
        int expected = 2;

        int actual = solution.findNonMinOrMax(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2]
        // Output: -1
        int[] nums = new int[]{1, 2};
        int expected = -1;

        int actual = solution.findNonMinOrMax(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,1,3]
        // Output: 2
        int[] nums = new int[]{2, 1, 3};
        int expected = 2;

        int actual = solution.findNonMinOrMax(nums);

        assertEquals(expected, actual);
    }
}
