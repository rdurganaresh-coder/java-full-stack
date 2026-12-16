package leetcode.heaps.lc_2500_delete_greatest_value_in_each_row.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2500_DeleteGreatestValueInEachRow}.
 * Problem: Delete Greatest Value in Each Row - https://leetcode.com/problems/delete-greatest-value-in-each-row/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution2500_DeleteGreatestValueInEachRowTest {

    private final Solution2500_DeleteGreatestValueInEachRow solution = new Solution2500_DeleteGreatestValueInEachRow();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,2,4],[3,3,1]]
        // Output: 8
        int[][] grid = new int[][]{{1, 2, 4}, {3, 3, 1}};
        int expected = 8;

        int actual = solution.deleteGreatestValue(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[10]]
        // Output: 10
        int[][] grid = new int[][]{{10}};
        int expected = 10;

        int actual = solution.deleteGreatestValue(grid);

        assertEquals(expected, actual);
    }
}
