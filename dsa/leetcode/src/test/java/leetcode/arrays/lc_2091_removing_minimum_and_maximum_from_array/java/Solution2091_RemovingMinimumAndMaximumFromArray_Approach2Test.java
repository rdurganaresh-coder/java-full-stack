package leetcode.arrays.lc_2091_removing_minimum_and_maximum_from_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2091_RemovingMinimumAndMaximumFromArray_Approach2}.
 * Problem: Removing Minimum and Maximum From Array - https://leetcode.com/problems/removing-minimum-and-maximum-from-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2091_RemovingMinimumAndMaximumFromArray_Approach2Test {

    private final Solution2091_RemovingMinimumAndMaximumFromArray_Approach2 solution = new Solution2091_RemovingMinimumAndMaximumFromArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,10,7,5,4,1,8,6]
        // Output: 5
        int[] nums = new int[]{2, 10, 7, 5, 4, 1, 8, 6};
        int expected = 5;

        int actual = solution.minimumDeletions(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,-4,19,1,8,-2,-3,5]
        // Output: 3
        int[] nums = new int[]{0, -4, 19, 1, 8, -2, -3, 5};
        int expected = 3;

        int actual = solution.minimumDeletions(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [101]
        // Output: 1
        int[] nums = new int[]{101};
        int expected = 1;

        int actual = solution.minimumDeletions(nums);

        assertEquals(expected, actual);
    }
}
