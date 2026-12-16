package leetcode.two_pointers.lc_0832_flipping_an_image.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0832_FlippingAnImage_Approach1}.
 * Problem: Flipping an Image - https://leetcode.com/problems/flipping-an-image/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0832_FlippingAnImage_Approach1Test {

    private final Solution0832_FlippingAnImage_Approach1 solution = new Solution0832_FlippingAnImage_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  image = [[1,1,0],[1,0,1],[0,0,0]]
        // Output: [[1,0,0],[0,1,0],[1,1,1]]
        int[][] A = new int[][]{{1, 1, 0}, {1, 0, 1}, {0, 0, 0}};
        int[][] expected = new int[][]{{1, 0, 0}, {0, 1, 0}, {1, 1, 1}};

        int[][] actual = solution.flipAndInvertImage(A);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  image = [[1,1,0,0],[1,0,0,1],[0,1,1,1],[1,0,1,0]]
        // Output: [[1,1,0,0],[0,1,1,0],[0,0,0,1],[1,0,1,0]]
        int[][] A = new int[][]{{1, 1, 0, 0}, {1, 0, 0, 1}, {0, 1, 1, 1}, {1, 0, 1, 0}};
        int[][] expected = new int[][]{{1, 1, 0, 0}, {0, 1, 1, 0}, {0, 0, 0, 1}, {1, 0, 1, 0}};

        int[][] actual = solution.flipAndInvertImage(A);

        assertArrayEquals(expected, actual);
    }
}
