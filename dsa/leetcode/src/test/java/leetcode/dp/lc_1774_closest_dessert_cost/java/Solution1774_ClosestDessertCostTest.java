package leetcode.dp.lc_1774_closest_dessert_cost.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1774_ClosestDessertCost}.
 * Problem: Closest Dessert Cost - https://leetcode.com/problems/closest-dessert-cost/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1774_ClosestDessertCostTest {

    private final Solution1774_ClosestDessertCost solution = new Solution1774_ClosestDessertCost();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  baseCosts = [1,7], toppingCosts = [3,4], target = 10
        // Output: 10
        int[] baseCosts = new int[]{1, 7};
        int[] toppingCosts = new int[]{3, 4};
        int target = 10;
        int expected = 10;

        int actual = solution.closestCost(baseCosts, toppingCosts, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  baseCosts = [2,3], toppingCosts = [4,5,100], target = 18
        // Output: 17
        int[] baseCosts = new int[]{2, 3};
        int[] toppingCosts = new int[]{4, 5, 100};
        int target = 18;
        int expected = 17;

        int actual = solution.closestCost(baseCosts, toppingCosts, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  baseCosts = [3,10], toppingCosts = [2,5], target = 9
        // Output: 8
        int[] baseCosts = new int[]{3, 10};
        int[] toppingCosts = new int[]{2, 5};
        int target = 9;
        int expected = 8;

        int actual = solution.closestCost(baseCosts, toppingCosts, target);

        assertEquals(expected, actual);
    }
}
