package leetcode.arrays.lc_2952_minimum_number_of_coins_to_be_added.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2952_MinimumNumberOfCoinsToBeAdded}.
 * Problem: Minimum Number of Coins to be Added - https://leetcode.com/problems/minimum-number-of-coins-to-be-added/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2952_MinimumNumberOfCoinsToBeAddedTest {

    private final Solution2952_MinimumNumberOfCoinsToBeAdded solution = new Solution2952_MinimumNumberOfCoinsToBeAdded();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  coins = [1,4,10], target = 19
        // Output: 2
        int[] coins = new int[]{1, 4, 10};
        int target = 19;
        int expected = 2;

        int actual = solution.minimumAddedCoins(coins, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  coins = [1,4,10,5,7,19], target = 19
        // Output: 1
        int[] coins = new int[]{1, 4, 10, 5, 7, 19};
        int target = 19;
        int expected = 1;

        int actual = solution.minimumAddedCoins(coins, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  coins = [1,1,1], target = 20
        // Output: 3
        int[] coins = new int[]{1, 1, 1};
        int target = 20;
        int expected = 3;

        int actual = solution.minimumAddedCoins(coins, target);

        assertEquals(expected, actual);
    }
}
