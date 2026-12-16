package leetcode.dp.lc_0213_house_robber_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0213_HouseRobberIi_Approach1}.
 * Problem: House Robber II - https://leetcode.com/problems/house-robber-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0213_HouseRobberIi_Approach1Test {

    private final Solution0213_HouseRobberIi_Approach1 solution = new Solution0213_HouseRobberIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,2]
        // Output: 3
        int[] nums = new int[]{2, 3, 2};
        int expected = 3;

        int actual = solution.rob(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,1]
        // Output: 4
        int[] nums = new int[]{1, 2, 3, 1};
        int expected = 4;

        int actual = solution.rob(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3]
        // Output: 3
        int[] nums = new int[]{1, 2, 3};
        int expected = 3;

        int actual = solution.rob(nums);

        assertEquals(expected, actual);
    }
}
