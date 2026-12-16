package leetcode.arrays.lc_0485_max_consecutive_ones.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0485_MaxConsecutiveOnes_Approach1}.
 * Problem: Max Consecutive Ones - https://leetcode.com/problems/max-consecutive-ones/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0485_MaxConsecutiveOnes_Approach1Test {

    private final Solution0485_MaxConsecutiveOnes_Approach1 solution = new Solution0485_MaxConsecutiveOnes_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,1,0,1,1,1]
        // Output: 3
        int[] nums = new int[]{1, 1, 0, 1, 1, 1};
        int expected = 3;

        int actual = solution.findMaxConsecutiveOnes(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,0,1,1,0,1]
        // Output: 2
        int[] nums = new int[]{1, 0, 1, 1, 0, 1};
        int expected = 2;

        int actual = solution.findMaxConsecutiveOnes(nums);

        assertEquals(expected, actual);
    }
}
