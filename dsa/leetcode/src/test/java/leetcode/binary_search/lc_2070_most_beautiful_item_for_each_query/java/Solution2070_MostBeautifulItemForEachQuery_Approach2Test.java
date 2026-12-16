package leetcode.binary_search.lc_2070_most_beautiful_item_for_each_query.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2070_MostBeautifulItemForEachQuery_Approach2}.
 * Problem: Most Beautiful Item for Each Query - https://leetcode.com/problems/most-beautiful-item-for-each-query/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2070_MostBeautifulItemForEachQuery_Approach2Test {

    private final Solution2070_MostBeautifulItemForEachQuery_Approach2 solution = new Solution2070_MostBeautifulItemForEachQuery_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  items = [[1,2],[3,2],[2,4],[5,6],[3,5]], queries = [1,2,3,4,5,6]
        // Output: [2,4,5,5,6,6]
        int[][] items = new int[][]{{1, 2}, {3, 2}, {2, 4}, {5, 6}, {3, 5}};
        int[] queries = new int[]{1, 2, 3, 4, 5, 6};
        int[] expected = new int[]{2, 4, 5, 5, 6, 6};

        int[] actual = solution.maximumBeauty(items, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  items = [[1,2],[1,2],[1,3],[1,4]], queries = [1]
        // Output: [4]
        int[][] items = new int[][]{{1, 2}, {1, 2}, {1, 3}, {1, 4}};
        int[] queries = new int[]{1};
        int[] expected = new int[]{4};

        int[] actual = solution.maximumBeauty(items, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  items = [[10,1000]], queries = [5]
        // Output: [0]
        int[][] items = new int[][]{{10, 1000}};
        int[] queries = new int[]{5};
        int[] expected = new int[]{0};

        int[] actual = solution.maximumBeauty(items, queries);

        assertArrayEquals(expected, actual);
    }
}
