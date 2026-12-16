package leetcode.dp.lc_2830_maximize_the_profit_as_the_salesman.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2830_MaximizeTheProfitAsTheSalesman}.
 * Problem: Maximize the Profit as the Salesman - https://leetcode.com/problems/maximize-the-profit-as-the-salesman/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2830_MaximizeTheProfitAsTheSalesmanTest {

    private final Solution2830_MaximizeTheProfitAsTheSalesman solution = new Solution2830_MaximizeTheProfitAsTheSalesman();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, offers = [[0,0,1],[0,2,2],[1,3,2]]
        // Output: 3
        int n = 5;
        List<List<Integer>> offers = new ArrayList<>(List.of(List.of(0, 0, 1), List.of(0, 2, 2), List.of(1, 3, 2)));
        int expected = 3;

        int actual = solution.maximizeTheProfit(n, offers);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, offers = [[0,0,1],[0,2,10],[1,3,2]]
        // Output: 10
        int n = 5;
        List<List<Integer>> offers = new ArrayList<>(List.of(List.of(0, 0, 1), List.of(0, 2, 10), List.of(1, 3, 2)));
        int expected = 10;

        int actual = solution.maximizeTheProfit(n, offers);

        assertEquals(expected, actual);
    }
}
