package leetcode.dp.lc_2289_steps_to_make_array_non_decreasing.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2289_StepsToMakeArrayNonDecreasing_Approach2}.
 * Problem: Steps to Make Array Non-decreasing - https://leetcode.com/problems/steps-to-make-array-non-decreasing/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2289_StepsToMakeArrayNonDecreasing_Approach2Test {

    private final Solution2289_StepsToMakeArrayNonDecreasing_Approach2 solution = new Solution2289_StepsToMakeArrayNonDecreasing_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [5,3,4,4,7,3,6,11,8,5,11]
        // Output: 3
        int[] nums = new int[]{5, 3, 4, 4, 7, 3, 6, 11, 8, 5, 11};
        int expected = 3;

        int actual = solution.totalSteps(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,5,7,7,13]
        // Output: 0
        int[] nums = new int[]{4, 5, 7, 7, 13};
        int expected = 0;

        int actual = solution.totalSteps(nums);

        assertEquals(expected, actual);
    }
}
