package leetcode.arrays.lc_0985_sum_of_even_numbers_after_queries.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0985_SumOfEvenNumbersAfterQueries}.
 * Problem: Sum of Even Numbers After Queries - https://leetcode.com/problems/sum-of-even-numbers-after-queries/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0985_SumOfEvenNumbersAfterQueriesTest {

    private final Solution0985_SumOfEvenNumbersAfterQueries solution = new Solution0985_SumOfEvenNumbersAfterQueries();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4], queries = [[1,0],[-3,1],[-4,0],[2,3]]
        // Output: [8,6,2,4]
        int[] A = new int[]{1, 2, 3, 4};
        int[][] queries = new int[][]{{1, 0}, {-3, 1}, {-4, 0}, {2, 3}};
        int[] expected = new int[]{8, 6, 2, 4};

        int[] actual = solution.sumEvenAfterQueries(A, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1], queries = [[4,0]]
        // Output: [0]
        int[] A = new int[]{1};
        int[][] queries = new int[][]{{4, 0}};
        int[] expected = new int[]{0};

        int[] actual = solution.sumEvenAfterQueries(A, queries);

        assertArrayEquals(expected, actual);
    }
}
