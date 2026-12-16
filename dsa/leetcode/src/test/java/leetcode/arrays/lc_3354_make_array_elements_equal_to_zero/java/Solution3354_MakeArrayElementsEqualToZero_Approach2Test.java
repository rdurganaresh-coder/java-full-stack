package leetcode.arrays.lc_3354_make_array_elements_equal_to_zero.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3354_MakeArrayElementsEqualToZero_Approach2}.
 * Problem: Make Array Elements Equal to Zero - https://leetcode.com/problems/make-array-elements-equal-to-zero/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3354_MakeArrayElementsEqualToZero_Approach2Test {

    private final Solution3354_MakeArrayElementsEqualToZero_Approach2 solution = new Solution3354_MakeArrayElementsEqualToZero_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,0,2,0,3]
        // Output: 2
        int[] nums = new int[]{1, 0, 2, 0, 3};
        int expected = 2;

        int actual = solution.countValidSelections(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,3,4,0,4,1,0]
        // Output: 0
        int[] nums = new int[]{2, 3, 4, 0, 4, 1, 0};
        int expected = 0;

        int actual = solution.countValidSelections(nums);

        assertEquals(expected, actual);
    }
}
