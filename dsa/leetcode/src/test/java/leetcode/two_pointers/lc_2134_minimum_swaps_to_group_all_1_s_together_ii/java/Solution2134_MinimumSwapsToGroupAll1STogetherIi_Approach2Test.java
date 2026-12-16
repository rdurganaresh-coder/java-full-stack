package leetcode.two_pointers.lc_2134_minimum_swaps_to_group_all_1_s_together_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach2}.
 * Problem: Minimum Swaps to Group All 1's Together II - https://leetcode.com/problems/minimum-swaps-to-group-all-1s-together-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach2Test {

    private final Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach2 solution = new Solution2134_MinimumSwapsToGroupAll1STogetherIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [0,1,0,1,1,0,0]
        // Output: 1
        int[] nums = new int[]{0, 1, 0, 1, 1, 0, 0};
        int expected = 1;

        int actual = solution.minSwaps(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,1,1,1,0,0,1,1,0]
        // Output: 2
        int[] nums = new int[]{0, 1, 1, 1, 0, 0, 1, 1, 0};
        int expected = 2;

        int actual = solution.minSwaps(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,1,0,0,1]
        // Output: 0
        int[] nums = new int[]{1, 1, 0, 0, 1};
        int expected = 0;

        int actual = solution.minSwaps(nums);

        assertEquals(expected, actual);
    }
}
