package leetcode.matrix.lc_2906_construct_product_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2906_ConstructProductMatrix_Approach3}.
 * Problem: Construct Product Matrix - https://leetcode.com/problems/construct-product-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2906_ConstructProductMatrix_Approach3Test {

    private final Solution2906_ConstructProductMatrix_Approach3 solution = new Solution2906_ConstructProductMatrix_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,2],[3,4]]
        // Output: [[24,12],[8,6]]
        int[][] grid = new int[][]{{1, 2}, {3, 4}};
        int[][] expected = new int[][]{{24, 12}, {8, 6}};

        int[][] actual = solution.constructProductMatrix(grid);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[12345],[2],[1]]
        // Output: [[2],[0],[0]]
        int[][] grid = new int[][]{{12345}, {2}, {1}};
        int[][] expected = new int[][]{{2}, {0}, {0}};

        int[][] actual = solution.constructProductMatrix(grid);

        assertArrayEquals(expected, actual);
    }
}
