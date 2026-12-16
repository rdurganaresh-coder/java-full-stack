package leetcode.dp.lc_0740_delete_and_earn.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0740_DeleteAndEarn}.
 * Problem: Delete and Earn - https://leetcode.com/problems/delete-and-earn/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0740_DeleteAndEarnTest {

    private final Solution0740_DeleteAndEarn solution = new Solution0740_DeleteAndEarn();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,4,2]
        // Output: 6
        int[] nums = new int[]{3, 4, 2};
        int expected = 6;

        int actual = solution.deleteAndEarn(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,2,3,3,3,4]
        // Output: 9
        int[] nums = new int[]{2, 2, 3, 3, 3, 4};
        int expected = 9;

        int actual = solution.deleteAndEarn(nums);

        assertEquals(expected, actual);
    }
}
