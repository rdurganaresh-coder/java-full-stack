package leetcode.dp.lc_2770_maximum_number_of_jumps_to_reach_the_last_index.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach2}.
 * Problem: Maximum Number of Jumps to Reach the Last Index - https://leetcode.com/problems/maximum-number-of-jumps-to-reach-the-last-index/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach2Test {

    private final Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach2 solution = new Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,6,4,1,2], target = 2
        // Output: 3
        int[] nums = new int[]{1, 3, 6, 4, 1, 2};
        int target = 2;
        int expected = 3;

        int actual = solution.maximumJumps(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,3,6,4,1,2], target = 3
        // Output: 5
        int[] nums = new int[]{1, 3, 6, 4, 1, 2};
        int target = 3;
        int expected = 5;

        int actual = solution.maximumJumps(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,3,6,4,1,2], target = 0
        // Output: -1
        int[] nums = new int[]{1, 3, 6, 4, 1, 2};
        int target = 0;
        int expected = -1;

        int actual = solution.maximumJumps(nums, target);

        assertEquals(expected, actual);
    }
}
