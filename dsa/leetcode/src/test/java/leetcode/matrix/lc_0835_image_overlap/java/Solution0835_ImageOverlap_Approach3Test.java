package leetcode.matrix.lc_0835_image_overlap.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0835_ImageOverlap_Approach3}.
 * Problem: Image Overlap - https://leetcode.com/problems/image-overlap/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0835_ImageOverlap_Approach3Test {

    private final Solution0835_ImageOverlap_Approach3 solution = new Solution0835_ImageOverlap_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  img1 = [[1,1,0],[0,1,0],[0,1,0]], img2 = [[0,0,0],[0,1,1],[0,0,1]]
        // Output: 3
        int[][] A = new int[][]{{1, 1, 0}, {0, 1, 0}, {0, 1, 0}};
        int[][] B = new int[][]{{0, 0, 0}, {0, 1, 1}, {0, 0, 1}};
        int expected = 3;

        int actual = solution.largestOverlap(A, B);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  img1 = [[1]], img2 = [[1]]
        // Output: 1
        int[][] A = new int[][]{{1}};
        int[][] B = new int[][]{{1}};
        int expected = 1;

        int actual = solution.largestOverlap(A, B);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  img1 = [[0]], img2 = [[0]]
        // Output: 0
        int[][] A = new int[][]{{0}};
        int[][] B = new int[][]{{0}};
        int expected = 0;

        int actual = solution.largestOverlap(A, B);

        assertEquals(expected, actual);
    }
}
