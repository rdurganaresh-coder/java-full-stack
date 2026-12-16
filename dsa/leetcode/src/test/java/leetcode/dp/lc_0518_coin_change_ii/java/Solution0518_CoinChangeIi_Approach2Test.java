package leetcode.dp.lc_0518_coin_change_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0518_CoinChangeIi_Approach2}.
 * Problem: Coin Change II - https://leetcode.com/problems/coin-change-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0518_CoinChangeIi_Approach2Test {

    private final Solution0518_CoinChangeIi_Approach2 solution = new Solution0518_CoinChangeIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  amount = 5, coins = [1,2,5]
        // Output: 4
        int amount = 5;
        int[] coins = new int[]{1, 2, 5};
        int expected = 4;

        int actual = solution.change(amount, coins);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  amount = 3, coins = [2]
        // Output: 0
        int amount = 3;
        int[] coins = new int[]{2};
        int expected = 0;

        int actual = solution.change(amount, coins);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  amount = 10, coins = [10]
        // Output: 1
        int amount = 10;
        int[] coins = new int[]{10};
        int expected = 1;

        int actual = solution.change(amount, coins);

        assertEquals(expected, actual);
    }
}
