package leetcode.binary_search.lc_1760_minimum_limit_of_balls_in_a_bag.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1760_MinimumLimitOfBallsInABag_Approach2}.
 * Problem: Minimum Limit of Balls in a Bag - https://leetcode.com/problems/minimum-limit-of-balls-in-a-bag/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1760_MinimumLimitOfBallsInABag_Approach2Test {

    private final Solution1760_MinimumLimitOfBallsInABag_Approach2 solution = new Solution1760_MinimumLimitOfBallsInABag_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [9], maxOperations = 2
        // Output: 3
        int[] nums = new int[]{9};
        int maxOperations = 2;
        int expected = 3;

        int actual = solution.minimumSize(nums, maxOperations);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,4,8,2], maxOperations = 4
        // Output: 2
        int[] nums = new int[]{2, 4, 8, 2};
        int maxOperations = 4;
        int expected = 2;

        int actual = solution.minimumSize(nums, maxOperations);

        assertEquals(expected, actual);
    }
}
