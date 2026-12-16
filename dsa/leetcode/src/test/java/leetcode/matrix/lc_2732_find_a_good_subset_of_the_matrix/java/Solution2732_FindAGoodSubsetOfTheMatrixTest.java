package leetcode.matrix.lc_2732_find_a_good_subset_of_the_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2732_FindAGoodSubsetOfTheMatrix}.
 * Problem: Find a Good Subset of the Matrix - https://leetcode.com/problems/find-a-good-subset-of-the-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2732_FindAGoodSubsetOfTheMatrixTest {

    private final Solution2732_FindAGoodSubsetOfTheMatrix solution = new Solution2732_FindAGoodSubsetOfTheMatrix();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,1,1,0],[0,0,0,1],[1,1,1,1]]
        // Output: [0,1]
        int[][] grid = new int[][]{{0, 1, 1, 0}, {0, 0, 0, 1}, {1, 1, 1, 1}};
        List<Integer> expected = List.of(0, 1);

        List<Integer> actual = solution.goodSubsetofBinaryMatrix(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[0]]
        // Output: [0]
        int[][] grid = new int[][]{{0}};
        List<Integer> expected = List.of(0);

        List<Integer> actual = solution.goodSubsetofBinaryMatrix(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,1,1],[1,1,1]]
        // Output: []
        int[][] grid = new int[][]{{1, 1, 1}, {1, 1, 1}};
        List<Integer> expected = List.of();

        List<Integer> actual = solution.goodSubsetofBinaryMatrix(grid);

        assertEquals(expected, actual);
    }
}
