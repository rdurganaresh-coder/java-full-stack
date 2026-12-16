package leetcode.matrix.lc_0661_image_smoother.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0661_ImageSmoother_Approach3}.
 * Problem: Image Smoother - https://leetcode.com/problems/image-smoother/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0661_ImageSmoother_Approach3Test {

    private final Solution0661_ImageSmoother_Approach3 solution = new Solution0661_ImageSmoother_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  img = [[1,1,1],[1,0,1],[1,1,1]]
        // Output: [[0,0,0],[0,0,0],[0,0,0]]
        int[][] img = new int[][]{{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        int[][] expected = new int[][]{{0, 0, 0}, {0, 0, 0}, {0, 0, 0}};

        int[][] actual = solution.imageSmoother(img);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  img = [[100,200,100],[200,50,200],[100,200,100]]
        // Output: [[137,141,137],[141,138,141],[137,141,137]]
        int[][] img = new int[][]{{100, 200, 100}, {200, 50, 200}, {100, 200, 100}};
        int[][] expected = new int[][]{{137, 141, 137}, {141, 138, 141}, {137, 141, 137}};

        int[][] actual = solution.imageSmoother(img);

        assertArrayEquals(expected, actual);
    }
}
