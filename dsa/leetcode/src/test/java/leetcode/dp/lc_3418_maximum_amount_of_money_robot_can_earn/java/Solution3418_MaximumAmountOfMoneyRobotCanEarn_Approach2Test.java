package leetcode.dp.lc_3418_maximum_amount_of_money_robot_can_earn.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach2}.
 * Problem: Maximum Amount of Money Robot Can Earn - https://leetcode.com/problems/maximum-amount-of-money-robot-can-earn/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach2Test {

    private final Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach2 solution = new Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  coins = [[0,1,-1],[1,-2,3],[2,-3,4]]
        // Output: 8
        int[][] coins = new int[][]{{0, 1, -1}, {1, -2, 3}, {2, -3, 4}};
        int expected = 8;

        int actual = solution.maximumAmount(coins);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  coins = [[10,10,10],[10,10,10]]
        // Output: 40
        int[][] coins = new int[][]{{10, 10, 10}, {10, 10, 10}};
        int expected = 40;

        int actual = solution.maximumAmount(coins);

        assertEquals(expected, actual);
    }
}
