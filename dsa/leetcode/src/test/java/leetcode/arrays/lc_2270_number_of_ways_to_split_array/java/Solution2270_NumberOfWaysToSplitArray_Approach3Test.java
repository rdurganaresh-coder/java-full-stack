package leetcode.arrays.lc_2270_number_of_ways_to_split_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2270_NumberOfWaysToSplitArray_Approach3}.
 * Problem: Number of Ways to Split Array - https://leetcode.com/problems/number-of-ways-to-split-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2270_NumberOfWaysToSplitArray_Approach3Test {

    private final Solution2270_NumberOfWaysToSplitArray_Approach3 solution = new Solution2270_NumberOfWaysToSplitArray_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [10,4,-8,7]
        // Output: 2
        int[] nums = new int[]{10, 4, -8, 7};
        int expected = 2;

        int actual = solution.waysToSplitArray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,3,1,0]
        // Output: 2
        int[] nums = new int[]{2, 3, 1, 0};
        int expected = 2;

        int actual = solution.waysToSplitArray(nums);

        assertEquals(expected, actual);
    }
}
