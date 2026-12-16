package leetcode.dp.lc_0377_combination_sum_iv.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0377_CombinationSumIv}.
 * Problem: Combination Sum IV - https://leetcode.com/problems/combination-sum-iv/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0377_CombinationSumIvTest {

    private final Solution0377_CombinationSumIv solution = new Solution0377_CombinationSumIv();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3], target = 4
        // Output: 7
        int[] nums = new int[]{1, 2, 3};
        int target = 4;
        int expected = 7;

        int actual = solution.combinationSum4(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [9], target = 3
        // Output: 0
        int[] nums = new int[]{9};
        int target = 3;
        int expected = 0;

        int actual = solution.combinationSum4(nums, target);

        assertEquals(expected, actual);
    }
}
