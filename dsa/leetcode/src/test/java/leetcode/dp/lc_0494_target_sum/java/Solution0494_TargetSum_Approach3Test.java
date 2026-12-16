package leetcode.dp.lc_0494_target_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0494_TargetSum_Approach3}.
 * Problem: Target Sum - https://leetcode.com/problems/target-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0494_TargetSum_Approach3Test {

    private final Solution0494_TargetSum_Approach3 solution = new Solution0494_TargetSum_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,1,1,1,1], target = 3
        // Output: 5
        int[] nums = new int[]{1, 1, 1, 1, 1};
        int target = 3;
        int expected = 5;

        int actual = solution.findTargetSumWays(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1], target = 1
        // Output: 1
        int[] nums = new int[]{1};
        int target = 1;
        int expected = 1;

        int actual = solution.findTargetSumWays(nums, target);

        assertEquals(expected, actual);
    }
}
