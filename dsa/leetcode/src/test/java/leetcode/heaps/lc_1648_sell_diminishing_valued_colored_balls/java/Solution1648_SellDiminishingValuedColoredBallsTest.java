package leetcode.heaps.lc_1648_sell_diminishing_valued_colored_balls.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1648_SellDiminishingValuedColoredBalls}.
 * Problem: Sell Diminishing-Valued Colored Balls - https://leetcode.com/problems/sell-diminishing-valued-colored-balls/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1648_SellDiminishingValuedColoredBallsTest {

    private final Solution1648_SellDiminishingValuedColoredBalls solution = new Solution1648_SellDiminishingValuedColoredBalls();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  inventory = [2,5], orders = 4
        // Output: 14
        int[] inventory = new int[]{2, 5};
        int orders = 4;
        int expected = 14;

        int actual = solution.maxProfit(inventory, orders);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  inventory = [3,5], orders = 6
        // Output: 19
        int[] inventory = new int[]{3, 5};
        int orders = 6;
        int expected = 19;

        int actual = solution.maxProfit(inventory, orders);

        assertEquals(expected, actual);
    }
}
