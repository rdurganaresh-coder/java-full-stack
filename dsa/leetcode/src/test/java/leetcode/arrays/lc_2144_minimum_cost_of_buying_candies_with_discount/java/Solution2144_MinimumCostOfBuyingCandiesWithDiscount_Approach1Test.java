package leetcode.arrays.lc_2144_minimum_cost_of_buying_candies_with_discount.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach1}.
 * Problem: Minimum Cost of Buying Candies With Discount - https://leetcode.com/problems/minimum-cost-of-buying-candies-with-discount/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach1Test {

    private final Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach1 solution = new Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  cost = [1,2,3]
        // Output: 5
        int[] cost = new int[]{1, 2, 3};
        int expected = 5;

        int actual = solution.minimumCost(cost);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  cost = [6,5,7,9,2,2]
        // Output: 23
        int[] cost = new int[]{6, 5, 7, 9, 2, 2};
        int expected = 23;

        int actual = solution.minimumCost(cost);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  cost = [5,5]
        // Output: 10
        int[] cost = new int[]{5, 5};
        int expected = 10;

        int actual = solution.minimumCost(cost);

        assertEquals(expected, actual);
    }
}
