package leetcode.dp.lc_1681_minimum_incompatibility.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1681_MinimumIncompatibility_Approach1}.
 * Problem: Minimum Incompatibility - https://leetcode.com/problems/minimum-incompatibility/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1681_MinimumIncompatibility_Approach1Test {

    private final Solution1681_MinimumIncompatibility_Approach1 solution = new Solution1681_MinimumIncompatibility_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,1,4], k = 2
        // Output: 4
        int[] nums = new int[]{1, 2, 1, 4};
        int k = 2;
        int expected = 4;

        int actual = solution.minimumIncompatibility(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [6,3,8,1,3,1,2,2], k = 4
        // Output: 6
        int[] nums = new int[]{6, 3, 8, 1, 3, 1, 2, 2};
        int k = 4;
        int expected = 6;

        int actual = solution.minimumIncompatibility(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [5,3,3,6,3,3], k = 3
        // Output: -1
        int[] nums = new int[]{5, 3, 3, 6, 3, 3};
        int k = 3;
        int expected = -1;

        int actual = solution.minimumIncompatibility(nums, k);

        assertEquals(expected, actual);
    }
}
