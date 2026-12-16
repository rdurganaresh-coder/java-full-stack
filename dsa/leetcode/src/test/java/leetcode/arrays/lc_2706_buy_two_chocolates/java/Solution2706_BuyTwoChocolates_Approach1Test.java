package leetcode.arrays.lc_2706_buy_two_chocolates.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2706_BuyTwoChocolates_Approach1}.
 * Problem: Buy Two Chocolates - https://leetcode.com/problems/buy-two-chocolates/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2706_BuyTwoChocolates_Approach1Test {

    private final Solution2706_BuyTwoChocolates_Approach1 solution = new Solution2706_BuyTwoChocolates_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  prices = [1,2,2], money = 3
        // Output: 0
        int[] prices = new int[]{1, 2, 2};
        int money = 3;
        int expected = 0;

        int actual = solution.buyChoco(prices, money);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  prices = [3,2,3], money = 3
        // Output: 3
        int[] prices = new int[]{3, 2, 3};
        int money = 3;
        int expected = 3;

        int actual = solution.buyChoco(prices, money);

        assertEquals(expected, actual);
    }
}
