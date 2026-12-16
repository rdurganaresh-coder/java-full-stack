package leetcode.dp.lc_0198_house_robber.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0198_HouseRobber}.
 * Problem: House Robber - https://leetcode.com/problems/house-robber/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0198_HouseRobberTest {

    private final Solution0198_HouseRobber solution = new Solution0198_HouseRobber();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,1]
        // Output: 4
        int[] nums = new int[]{1, 2, 3, 1};
        int expected = 4;

        int actual = solution.rob(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,7,9,3,1]
        // Output: 12
        int[] nums = new int[]{2, 7, 9, 3, 1};
        int expected = 12;

        int actual = solution.rob(nums);

        assertEquals(expected, actual);
    }
}
