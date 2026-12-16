package leetcode.matrix.lc_1329_sort_the_matrix_diagonally.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1329_SortTheMatrixDiagonally}.
 * Problem: Sort the Matrix Diagonally - https://leetcode.com/problems/sort-the-matrix-diagonally/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1329_SortTheMatrixDiagonallyTest {

    private final Solution1329_SortTheMatrixDiagonally solution = new Solution1329_SortTheMatrixDiagonally();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  mat = [[3,3,1,1],[2,2,1,2],[1,1,1,2]]
        // Output: [[1,1,1,1],[1,2,2,2],[1,2,3,3]]
        int[][] mat = new int[][]{{3, 3, 1, 1}, {2, 2, 1, 2}, {1, 1, 1, 2}};
        int[][] expected = new int[][]{{1, 1, 1, 1}, {1, 2, 2, 2}, {1, 2, 3, 3}};

        int[][] actual = solution.diagonalSort(mat);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  mat = [[11,25,66,1,69,7],[23,55,17,45,15,52],[75,31,36,44,58,8],[22,27,33,25,68,4],[84,28,14,11,5,50]]
        // Output: [[5,17,4,1,52,7],[11,11,25,45,8,69],[14,23,25,44,58,15],[22,27,31,36,50,66],[84,28,75,33,55,68]]
        int[][] mat = new int[][]{{11, 25, 66, 1, 69, 7}, {23, 55, 17, 45, 15, 52}, {75, 31, 36, 44, 58, 8}, {22, 27, 33, 25, 68, 4}, {84, 28, 14, 11, 5, 50}};
        int[][] expected = new int[][]{{5, 17, 4, 1, 52, 7}, {11, 11, 25, 45, 8, 69}, {14, 23, 25, 44, 58, 15}, {22, 27, 31, 36, 50, 66}, {84, 28, 75, 33, 55, 68}};

        int[][] actual = solution.diagonalSort(mat);

        assertArrayEquals(expected, actual);
    }
}
