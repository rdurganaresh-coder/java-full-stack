package leetcode.arrays.lc_1664_ways_to_make_a_fair_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1664_WaysToMakeAFairArray_Approach2}.
 * Problem: Ways to Make a Fair Array - https://leetcode.com/problems/ways-to-make-a-fair-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1664_WaysToMakeAFairArray_Approach2Test {

    private final Solution1664_WaysToMakeAFairArray_Approach2 solution = new Solution1664_WaysToMakeAFairArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,1,6,4]
        // Output: 1
        int[] nums = new int[]{2, 1, 6, 4};
        int expected = 1;

        int actual = solution.waysToMakeFair(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,1]
        // Output: 3
        int[] nums = new int[]{1, 1, 1};
        int expected = 3;

        int actual = solution.waysToMakeFair(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3]
        // Output: 0
        int[] nums = new int[]{1, 2, 3};
        int expected = 0;

        int actual = solution.waysToMakeFair(nums);

        assertEquals(expected, actual);
    }
}
