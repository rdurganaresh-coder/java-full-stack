package leetcode.two_pointers.lc_1877_minimize_maximum_pair_sum_in_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1877_MinimizeMaximumPairSumInArray_Approach2}.
 * Problem: Minimize Maximum Pair Sum in Array - https://leetcode.com/problems/minimize-maximum-pair-sum-in-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1877_MinimizeMaximumPairSumInArray_Approach2Test {

    private final Solution1877_MinimizeMaximumPairSumInArray_Approach2 solution = new Solution1877_MinimizeMaximumPairSumInArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,5,2,3]
        // Output: 7
        int[] nums = new int[]{3, 5, 2, 3};
        int expected = 7;

        int actual = solution.minPairSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,5,4,2,4,6]
        // Output: 8
        int[] nums = new int[]{3, 5, 4, 2, 4, 6};
        int expected = 8;

        int actual = solution.minPairSum(nums);

        assertEquals(expected, actual);
    }
}
