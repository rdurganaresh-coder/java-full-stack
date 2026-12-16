package leetcode.stacks_queues.lc_0962_maximum_width_ramp.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0962_MaximumWidthRamp_Approach1}.
 * Problem: Maximum Width Ramp - https://leetcode.com/problems/maximum-width-ramp/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0962_MaximumWidthRamp_Approach1Test {

    private final Solution0962_MaximumWidthRamp_Approach1 solution = new Solution0962_MaximumWidthRamp_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [6,0,8,2,1,5]
        // Output: 4
        int[] nums = new int[]{6, 0, 8, 2, 1, 5};
        int expected = 4;

        int actual = solution.maxWidthRamp(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [9,8,1,0,1,9,4,0,4,1]
        // Output: 7
        int[] nums = new int[]{9, 8, 1, 0, 1, 9, 4, 0, 4, 1};
        int expected = 7;

        int actual = solution.maxWidthRamp(nums);

        assertEquals(expected, actual);
    }
}
