package leetcode.dp.lc_0312_burst_balloons.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0312_BurstBalloons}.
 * Problem: Burst Balloons - https://leetcode.com/problems/burst-balloons/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0312_BurstBalloonsTest {

    private final Solution0312_BurstBalloons solution = new Solution0312_BurstBalloons();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,1,5,8]
        // Output: 167
        int[] nums = new int[]{3, 1, 5, 8};
        int expected = 167;

        int actual = solution.maxCoins(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,5]
        // Output: 10
        int[] nums = new int[]{1, 5};
        int expected = 10;

        int actual = solution.maxCoins(nums);

        assertEquals(expected, actual);
    }
}
