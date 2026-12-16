package leetcode.dp.lc_2560_house_robber_iv.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2560_HouseRobberIv_Approach1}.
 * Problem: House Robber IV - https://leetcode.com/problems/house-robber-iv/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2560_HouseRobberIv_Approach1Test {

    private final Solution2560_HouseRobberIv_Approach1 solution = new Solution2560_HouseRobberIv_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,5,9], k = 2
        // Output: 5
        int[] nums = new int[]{2, 3, 5, 9};
        int k = 2;
        int expected = 5;

        int actual = solution.minCapability(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,7,9,3,1], k = 2
        // Output: 2
        int[] nums = new int[]{2, 7, 9, 3, 1};
        int k = 2;
        int expected = 2;

        int actual = solution.minCapability(nums, k);

        assertEquals(expected, actual);
    }
}
