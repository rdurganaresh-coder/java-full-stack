package leetcode.arrays.lc_3219_minimum_cost_for_cutting_cake_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3219_MinimumCostForCuttingCakeIi}.
 * Problem: Minimum Cost for Cutting Cake II - https://leetcode.com/problems/minimum-cost-for-cutting-cake-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3219_MinimumCostForCuttingCakeIiTest {

    private final Solution3219_MinimumCostForCuttingCakeIi solution = new Solution3219_MinimumCostForCuttingCakeIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  m = 3, n = 2, horizontalCut = [1,3], verticalCut = [5]
        // Output: 13
        int m = 3;
        int n = 2;
        int[] horizontalCut = new int[]{1, 3};
        int[] verticalCut = new int[]{5};
        long expected = 13L;

        long actual = solution.minimumCost(m, n, horizontalCut, verticalCut);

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
        long expected = 15L;

        long actual = solution.minimumCost(m, n, horizontalCut, verticalCut);

        assertEquals(expected, actual);
    }
}
