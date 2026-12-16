package leetcode.arrays.lc_0525_contiguous_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0525_ContiguousArray_Approach3}.
 * Problem: Contiguous Array - https://leetcode.com/problems/contiguous-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0525_ContiguousArray_Approach3Test {

    private final Solution0525_ContiguousArray_Approach3 solution = new Solution0525_ContiguousArray_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [0,1]
        // Output: 2
        int[] nums = new int[]{0, 1};
        int expected = 2;

        int actual = solution.findMaxLength(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,1,0]
        // Output: 2
        int[] nums = new int[]{0, 1, 0};
        int expected = 2;

        int actual = solution.findMaxLength(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [0,1,1,1,1,1,0,0,0]
        // Output: 6
        int[] nums = new int[]{0, 1, 1, 1, 1, 1, 0, 0, 0};
        int expected = 6;

        int actual = solution.findMaxLength(nums);

        assertEquals(expected, actual);
    }
}
