package leetcode.dp.lc_2944_minimum_number_of_coins_for_fruits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2944_MinimumNumberOfCoinsForFruits}.
 * Problem: Minimum Number of Coins for Fruits - https://leetcode.com/problems/minimum-number-of-coins-for-fruits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2944_MinimumNumberOfCoinsForFruitsTest {

    private final Solution2944_MinimumNumberOfCoinsForFruits solution = new Solution2944_MinimumNumberOfCoinsForFruits();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  prices = [3,1,2]
        // Output: 4
        int[] prices = new int[]{3, 1, 2};
        int expected = 4;

        int actual = solution.minimumCoins(prices);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  prices = [1,10,1,1]
        // Output: 2
        int[] prices = new int[]{1, 10, 1, 1};
        int expected = 2;

        int actual = solution.minimumCoins(prices);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  prices = [26,18,6,12,49,7,45,45]
        // Output: 39
        int[] prices = new int[]{26, 18, 6, 12, 49, 7, 45, 45};
        int expected = 39;

        int actual = solution.minimumCoins(prices);

        assertEquals(expected, actual);
    }
}
