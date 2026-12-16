package leetcode.math_bits.lc_2438_range_product_queries_of_powers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2438_RangeProductQueriesOfPowers_Approach2}.
 * Problem: Range Product Queries of Powers - https://leetcode.com/problems/range-product-queries-of-powers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2438_RangeProductQueriesOfPowers_Approach2Test {

    private final Solution2438_RangeProductQueriesOfPowers_Approach2 solution = new Solution2438_RangeProductQueriesOfPowers_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 15, queries = [[0,1],[2,2],[0,3]]
        // Output: [2,4,64]
        int n = 15;
        int[][] queries = new int[][]{{0, 1}, {2, 2}, {0, 3}};
        int[] expected = new int[]{2, 4, 64};

        int[] actual = solution.productQueries(n, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, queries = [[0,0]]
        // Output: [2]
        int n = 2;
        int[][] queries = new int[][]{{0, 0}};
        int[] expected = new int[]{2};

        int[] actual = solution.productQueries(n, queries);

        assertArrayEquals(expected, actual);
    }
}
