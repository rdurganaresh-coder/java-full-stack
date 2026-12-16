package leetcode.heaps.lc_2146_k_highest_ranked_items_within_a_price_range.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2146_KHighestRankedItemsWithinAPriceRange}.
 * Problem: K Highest Ranked Items Within a Price Range - https://leetcode.com/problems/k-highest-ranked-items-within-a-price-range/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2146_KHighestRankedItemsWithinAPriceRangeTest {

    private final Solution2146_KHighestRankedItemsWithinAPriceRange solution = new Solution2146_KHighestRankedItemsWithinAPriceRange();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,2,0,1],[1,3,0,1],[0,2,5,1]], pricing = [2,5], start = [0,0], k = 3
        // Output: [[0,1],[1,1],[2,1]]
        int[][] grid = new int[][]{{1, 2, 0, 1}, {1, 3, 0, 1}, {0, 2, 5, 1}};
        int[] pricing = new int[]{2, 5};
        int[] start = new int[]{0, 0};
        int k = 3;
        List<List<Integer>> expected = List.of(List.of(0, 1), List.of(1, 1), List.of(2, 1));

        List<List<Integer>> actual = solution.highestRankedKItems(grid, pricing, start, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,2,0,1],[1,3,3,1],[0,2,5,1]], pricing = [2,3], start = [2,3], k = 2
        // Output: [[2,1],[1,2]]
        int[][] grid = new int[][]{{1, 2, 0, 1}, {1, 3, 3, 1}, {0, 2, 5, 1}};
        int[] pricing = new int[]{2, 3};
        int[] start = new int[]{2, 3};
        int k = 2;
        List<List<Integer>> expected = List.of(List.of(2, 1), List.of(1, 2));

        List<List<Integer>> actual = solution.highestRankedKItems(grid, pricing, start, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,1,1],[0,0,1],[2,3,4]], pricing = [2,3], start = [0,0], k = 3
        // Output: [[2,1],[2,0]]
        int[][] grid = new int[][]{{1, 1, 1}, {0, 0, 1}, {2, 3, 4}};
        int[] pricing = new int[]{2, 3};
        int[] start = new int[]{0, 0};
        int k = 3;
        List<List<Integer>> expected = List.of(List.of(2, 1), List.of(2, 0));

        List<List<Integer>> actual = solution.highestRankedKItems(grid, pricing, start, k);

        assertEquals(expected, actual);
    }
}
