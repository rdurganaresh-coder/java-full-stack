package leetcode.arrays.lc_1833_maximum_ice_cream_bars.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1833_MaximumIceCreamBars}.
 * Problem: Maximum Ice Cream Bars - https://leetcode.com/problems/maximum-ice-cream-bars/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1833_MaximumIceCreamBarsTest {

    private final Solution1833_MaximumIceCreamBars solution = new Solution1833_MaximumIceCreamBars();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  costs = [1,3,2,4,1], coins = 7
        // Output: 4
        int[] costs = new int[]{1, 3, 2, 4, 1};
        int coins = 7;
        int expected = 4;

        int actual = solution.maxIceCream(costs, coins);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  costs = [10,6,8,7,7,8], coins = 5
        // Output: 0
        int[] costs = new int[]{10, 6, 8, 7, 7, 8};
        int coins = 5;
        int expected = 0;

        int actual = solution.maxIceCream(costs, coins);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  costs = [1,6,3,1,2,5], coins = 20
        // Output: 6
        int[] costs = new int[]{1, 6, 3, 1, 2, 5};
        int coins = 20;
        int expected = 6;

        int actual = solution.maxIceCream(costs, coins);

        assertEquals(expected, actual);
    }
}
