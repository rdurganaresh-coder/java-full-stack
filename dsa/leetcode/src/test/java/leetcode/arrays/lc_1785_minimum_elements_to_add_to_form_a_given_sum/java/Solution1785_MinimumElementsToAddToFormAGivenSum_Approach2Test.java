package leetcode.arrays.lc_1785_minimum_elements_to_add_to_form_a_given_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1785_MinimumElementsToAddToFormAGivenSum_Approach2}.
 * Problem: Minimum Elements to Add to Form a Given Sum - https://leetcode.com/problems/minimum-elements-to-add-to-form-a-given-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1785_MinimumElementsToAddToFormAGivenSum_Approach2Test {

    private final Solution1785_MinimumElementsToAddToFormAGivenSum_Approach2 solution = new Solution1785_MinimumElementsToAddToFormAGivenSum_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,-1,1], limit = 3, goal = -4
        // Output: 2
        int[] nums = new int[]{1, -1, 1};
        int limit = 3;
        int goal = -4;
        int expected = 2;

        int actual = solution.minElements(nums, limit, goal);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,-10,9,1], limit = 100, goal = 0
        // Output: 1
        int[] nums = new int[]{1, -10, 9, 1};
        int limit = 100;
        int goal = 0;
        int expected = 1;

        int actual = solution.minElements(nums, limit, goal);

        assertEquals(expected, actual);
    }
}
