package leetcode.dp.lc_3218_minimum_cost_for_cutting_cake_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3218_MinimumCostForCuttingCakeI}.
 * Problem: Minimum Cost for Cutting Cake I - https://leetcode.com/problems/minimum-cost-for-cutting-cake-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3218_MinimumCostForCuttingCakeITest {

    private final Solution3218_MinimumCostForCuttingCakeI solution = new Solution3218_MinimumCostForCuttingCakeI();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  m = 3, n = 2, horizontalCut = [1,3], verticalCut = [5]
        // Output: 13
        int m = 3;
        int n = 2;
        int[] horizontalCut = new int[]{1, 3};
        int[] verticalCut = new int[]{5};
        int expected = 13;

        int actual = solution.minimumCost(m, n, horizontalCut, verticalCut);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  m = 2, n = 2, horizontalCut = [7], verticalCut = [4]
        // Output: 15
        int m = 2;
        int n = 2;
        int[] horizontalCut = new int[]{7};
        int[] verticalCut = new int[]{4};
        int expected = 15;

        int actual = solution.minimumCost(m, n, horizontalCut, verticalCut);

        assertEquals(expected, actual);
    }
}
