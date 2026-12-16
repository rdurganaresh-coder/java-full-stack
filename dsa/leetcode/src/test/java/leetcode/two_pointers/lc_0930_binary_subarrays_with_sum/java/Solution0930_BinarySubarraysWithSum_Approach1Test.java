package leetcode.two_pointers.lc_0930_binary_subarrays_with_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0930_BinarySubarraysWithSum_Approach1}.
 * Problem: Binary Subarrays With Sum - https://leetcode.com/problems/binary-subarrays-with-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0930_BinarySubarraysWithSum_Approach1Test {

    private final Solution0930_BinarySubarraysWithSum_Approach1 solution = new Solution0930_BinarySubarraysWithSum_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,0,1,0,1], goal = 2
        // Output: 4
        int[] nums = new int[]{1, 0, 1, 0, 1};
        int goal = 2;
        int expected = 4;

        int actual = solution.numSubarraysWithSum(nums, goal);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,0,0,0,0], goal = 0
        // Output: 15
        int[] nums = new int[]{0, 0, 0, 0, 0};
        int goal = 0;
        int expected = 15;

        int actual = solution.numSubarraysWithSum(nums, goal);

        assertEquals(expected, actual);
    }
}
