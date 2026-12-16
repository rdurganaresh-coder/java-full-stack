package leetcode.arrays.lc_0565_array_nesting.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0565_ArrayNesting_Approach2}.
 * Problem: Array Nesting - https://leetcode.com/problems/array-nesting/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0565_ArrayNesting_Approach2Test {

    private final Solution0565_ArrayNesting_Approach2 solution = new Solution0565_ArrayNesting_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [5,4,0,3,1,6,2]
        // Output: 4
        int[] nums = new int[]{5, 4, 0, 3, 1, 6, 2};
        int expected = 4;

        int actual = solution.arrayNesting(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,1,2]
        // Output: 1
        int[] nums = new int[]{0, 1, 2};
        int expected = 1;

        int actual = solution.arrayNesting(nums);

        assertEquals(expected, actual);
    }
}
