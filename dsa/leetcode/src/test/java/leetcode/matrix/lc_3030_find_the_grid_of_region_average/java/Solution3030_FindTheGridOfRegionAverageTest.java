package leetcode.matrix.lc_3030_find_the_grid_of_region_average.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3030_FindTheGridOfRegionAverage}.
 * Problem: Find the Grid of Region Average - https://leetcode.com/problems/find-the-grid-of-region-average/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution3030_FindTheGridOfRegionAverageTest {

    private final Solution3030_FindTheGridOfRegionAverage solution = new Solution3030_FindTheGridOfRegionAverage();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  image = [[5,6,7,10],[8,9,10,10],[11,12,13,10]], threshold = 3
        // Output: [[9,9,9,9],[9,9,9,9],[9,9,9,9]]
        int[][] image = new int[][]{{5, 6, 7, 10}, {8, 9, 10, 10}, {11, 12, 13, 10}};
        int threshold = 3;
        int[][] expected = new int[][]{{9, 9, 9, 9}, {9, 9, 9, 9}, {9, 9, 9, 9}};

        int[][] actual = solution.resultGrid(image, threshold);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  image = [[10,20,30],[15,25,35],[20,30,40],[25,35,45]], threshold = 12
        // Output: [[25,25,25],[27,27,27],[27,27,27],[30,30,30]]
        int[][] image = new int[][]{{10, 20, 30}, {15, 25, 35}, {20, 30, 40}, {25, 35, 45}};
        int threshold = 12;
        int[][] expected = new int[][]{{25, 25, 25}, {27, 27, 27}, {27, 27, 27}, {30, 30, 30}};

        int[][] actual = solution.resultGrid(image, threshold);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  image = [[5,6,7],[8,9,10],[11,12,13]], threshold = 1
        // Output: [[5,6,7],[8,9,10],[11,12,13]]
        int[][] image = new int[][]{{5, 6, 7}, {8, 9, 10}, {11, 12, 13}};
        int threshold = 1;
        int[][] expected = new int[][]{{5, 6, 7}, {8, 9, 10}, {11, 12, 13}};

        int[][] actual = solution.resultGrid(image, threshold);

        assertArrayEquals(expected, actual);
    }
}
