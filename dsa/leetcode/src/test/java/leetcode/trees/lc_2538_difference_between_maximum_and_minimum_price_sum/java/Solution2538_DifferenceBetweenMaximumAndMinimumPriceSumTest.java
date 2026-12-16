package leetcode.trees.lc_2538_difference_between_maximum_and_minimum_price_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2538_DifferenceBetweenMaximumAndMinimumPriceSum}.
 * Problem: Difference Between Maximum and Minimum Price Sum - https://leetcode.com/problems/difference-between-maximum-and-minimum-price-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2538_DifferenceBetweenMaximumAndMinimumPriceSumTest {

    private final Solution2538_DifferenceBetweenMaximumAndMinimumPriceSum solution = new Solution2538_DifferenceBetweenMaximumAndMinimumPriceSum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 6, edges = [[0,1],[1,2],[1,3],[3,4],[3,5]], price = [9,8,7,6,10,5]
        // Output: 24
        int n = 6;
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {1, 3}, {3, 4}, {3, 5}};
        int[] price = new int[]{9, 8, 7, 6, 10, 5};
        long expected = 24L;

        long actual = solution.maxOutput(n, edges, price);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, edges = [[0,1],[1,2]], price = [1,1,1]
        // Output: 2
        int n = 3;
        int[][] edges = new int[][]{{0, 1}, {1, 2}};
        int[] price = new int[]{1, 1, 1};
        long expected = 2L;

        long actual = solution.maxOutput(n, edges, price);

        assertEquals(expected, actual);
    }
}
