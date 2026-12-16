package leetcode.dp.lc_0879_profitable_schemes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0879_ProfitableSchemes}.
 * Problem: Profitable Schemes - https://leetcode.com/problems/profitable-schemes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0879_ProfitableSchemesTest {

    private final Solution0879_ProfitableSchemes solution = new Solution0879_ProfitableSchemes();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, minProfit = 3, group = [2,2], profit = [2,3]
        // Output: 2
        int n = 5;
        int minProfit = 3;
        int[] group = new int[]{2, 2};
        int[] profit = new int[]{2, 3};
        int expected = 2;

        int actual = solution.profitableSchemes(n, minProfit, group, profit);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 10, minProfit = 5, group = [2,3,5], profit = [6,7,8]
        // Output: 7
        int n = 10;
        int minProfit = 5;
        int[] group = new int[]{2, 3, 5};
        int[] profit = new int[]{6, 7, 8};
        int expected = 7;

        int actual = solution.profitableSchemes(n, minProfit, group, profit);

        assertEquals(expected, actual);
    }
}
