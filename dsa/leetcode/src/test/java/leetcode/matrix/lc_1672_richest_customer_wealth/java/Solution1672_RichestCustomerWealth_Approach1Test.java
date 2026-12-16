package leetcode.matrix.lc_1672_richest_customer_wealth.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1672_RichestCustomerWealth_Approach1}.
 * Problem: Richest Customer Wealth - https://leetcode.com/problems/richest-customer-wealth/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1672_RichestCustomerWealth_Approach1Test {

    private final Solution1672_RichestCustomerWealth_Approach1 solution = new Solution1672_RichestCustomerWealth_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  accounts = [[1,2,3],[3,2,1]]
        // Output: 6
        int[][] accounts = new int[][]{{1, 2, 3}, {3, 2, 1}};
        int expected = 6;

        int actual = solution.maximumWealth(accounts);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  accounts = [[1,5],[7,3],[3,5]]
        // Output: 10
        int[][] accounts = new int[][]{{1, 5}, {7, 3}, {3, 5}};
        int expected = 10;

        int actual = solution.maximumWealth(accounts);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  accounts = [[2,8,7],[7,1,3],[1,9,5]]
        // Output: 17
        int[][] accounts = new int[][]{{2, 8, 7}, {7, 1, 3}, {1, 9, 5}};
        int expected = 17;

        int actual = solution.maximumWealth(accounts);

        assertEquals(expected, actual);
    }
}
