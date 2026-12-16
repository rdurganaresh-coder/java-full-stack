package leetcode.trees.lc_2421_number_of_good_paths.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2421_NumberOfGoodPaths}.
 * Problem: Number of Good Paths - https://leetcode.com/problems/number-of-good-paths/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2421_NumberOfGoodPathsTest {

    private final Solution2421_NumberOfGoodPaths solution = new Solution2421_NumberOfGoodPaths();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  vals = [1,3,2,1,3], edges = [[0,1],[0,2],[2,3],[2,4]]
        // Output: 6
        int[] vals = new int[]{1, 3, 2, 1, 3};
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {2, 3}, {2, 4}};
        int expected = 6;

        int actual = solution.numberOfGoodPaths(vals, edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  vals = [1,1,2,2,3], edges = [[0,1],[1,2],[2,3],[2,4]]
        // Output: 7
        int[] vals = new int[]{1, 1, 2, 2, 3};
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {2, 3}, {2, 4}};
        int expected = 7;

        int actual = solution.numberOfGoodPaths(vals, edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  vals = [1], edges = []
        // Output: 1
        int[] vals = new int[]{1};
        int[][] edges = new int[][]{};
        int expected = 1;

        int actual = solution.numberOfGoodPaths(vals, edges);

        assertEquals(expected, actual);
    }
}
