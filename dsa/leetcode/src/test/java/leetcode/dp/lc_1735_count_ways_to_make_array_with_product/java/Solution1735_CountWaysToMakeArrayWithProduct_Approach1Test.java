package leetcode.dp.lc_1735_count_ways_to_make_array_with_product.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1735_CountWaysToMakeArrayWithProduct_Approach1}.
 * Problem: Count Ways to Make Array With Product - https://leetcode.com/problems/count-ways-to-make-array-with-product/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1735_CountWaysToMakeArrayWithProduct_Approach1Test {

    private final Solution1735_CountWaysToMakeArrayWithProduct_Approach1 solution = new Solution1735_CountWaysToMakeArrayWithProduct_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  queries = [[2,6],[5,1],[73,660]]
        // Output: [4,1,50734910]
        int[][] queries = new int[][]{{2, 6}, {5, 1}, {73, 660}};
        int[] expected = new int[]{4, 1, 50734910};

        int[] actual = solution.waysToFillArray(queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  queries = [[1,1],[2,2],[3,3],[4,4],[5,5]]
        // Output: [1,2,3,10,5]
        int[][] queries = new int[][]{{1, 1}, {2, 2}, {3, 3}, {4, 4}, {5, 5}};
        int[] expected = new int[]{1, 2, 3, 10, 5};

        int[] actual = solution.waysToFillArray(queries);

        assertArrayEquals(expected, actual);
    }
}
