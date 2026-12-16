package leetcode.arrays.lc_2567_minimum_score_by_changing_two_elements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2567_MinimumScoreByChangingTwoElements_Approach3}.
 * Problem: Minimum Score by Changing Two Elements - https://leetcode.com/problems/minimum-score-by-changing-two-elements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2567_MinimumScoreByChangingTwoElements_Approach3Test {

    private final Solution2567_MinimumScoreByChangingTwoElements_Approach3 solution = new Solution2567_MinimumScoreByChangingTwoElements_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,4,7,8,5]
        // Output: 3
        int[] nums = new int[]{1, 4, 7, 8, 5};
        int expected = 3;

        int actual = solution.minimizeSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,4,3]
        // Output: 0
        int[] nums = new int[]{1, 4, 3};
        int expected = 0;

        int actual = solution.minimizeSum(nums);

        assertEquals(expected, actual);
    }
}
