package leetcode.graphs.lc_1632_rank_transform_of_a_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1632_RankTransformOfAMatrix}.
 * Problem: Rank Transform of a Matrix - https://leetcode.com/problems/rank-transform-of-a-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1632_RankTransformOfAMatrixTest {

    private final Solution1632_RankTransformOfAMatrix solution = new Solution1632_RankTransformOfAMatrix();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matrix = [[1,2],[3,4]]
        // Output: [[1,2],[2,3]]
        int[][] matrix = new int[][]{{1, 2}, {3, 4}};
        int[][] expected = new int[][]{{1, 2}, {2, 3}};

        int[][] actual = solution.matrixRankTransform(matrix);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matrix = [[7,7],[7,7]]
        // Output: [[1,1],[1,1]]
        int[][] matrix = new int[][]{{7, 7}, {7, 7}};
        int[][] expected = new int[][]{{1, 1}, {1, 1}};

        int[][] actual = solution.matrixRankTransform(matrix);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  matrix = [[20,-21,14],[-19,4,19],[22,-47,24],[-19,4,19]]
        // Output: [[4,2,3],[1,3,4],[5,1,6],[1,3,4]]
        int[][] matrix = new int[][]{{20, -21, 14}, {-19, 4, 19}, {22, -47, 24}, {-19, 4, 19}};
        int[][] expected = new int[][]{{4, 2, 3}, {1, 3, 4}, {5, 1, 6}, {1, 3, 4}};

        int[][] actual = solution.matrixRankTransform(matrix);

        assertArrayEquals(expected, actual);
    }
}
