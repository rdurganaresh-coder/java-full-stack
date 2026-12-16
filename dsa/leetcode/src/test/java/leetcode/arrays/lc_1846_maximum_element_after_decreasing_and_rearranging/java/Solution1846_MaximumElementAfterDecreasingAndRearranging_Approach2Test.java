package leetcode.arrays.lc_1846_maximum_element_after_decreasing_and_rearranging.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach2}.
 * Problem: Maximum Element After Decreasing and Rearranging - https://leetcode.com/problems/maximum-element-after-decreasing-and-rearranging/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach2Test {

    private final Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach2 solution = new Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [2,2,1,2,1]
        // Output: 2
        int[] arr = new int[]{2, 2, 1, 2, 1};
        int expected = 2;

        int actual = solution.maximumElementAfterDecrementingAndRearranging(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [100,1,1000]
        // Output: 3
        int[] arr = new int[]{100, 1, 1000};
        int expected = 3;

        int actual = solution.maximumElementAfterDecrementingAndRearranging(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [1,2,3,4,5]
        // Output: 5
        int[] arr = new int[]{1, 2, 3, 4, 5};
        int expected = 5;

        int actual = solution.maximumElementAfterDecrementingAndRearranging(arr);

        assertEquals(expected, actual);
    }
}
