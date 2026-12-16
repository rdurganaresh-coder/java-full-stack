package leetcode.trees.lc_2250_count_number_of_rectangles_containing_each_point.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2250_CountNumberOfRectanglesContainingEachPoint}.
 * Problem: Count Number of Rectangles Containing Each Point - https://leetcode.com/problems/count-number-of-rectangles-containing-each-point/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2250_CountNumberOfRectanglesContainingEachPointTest {

    private final Solution2250_CountNumberOfRectanglesContainingEachPoint solution = new Solution2250_CountNumberOfRectanglesContainingEachPoint();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  rectangles = [[1,2],[2,3],[2,5]], points = [[2,1],[1,4]]
        // Output: [2,1]
        int[][] rectangles = new int[][]{{1, 2}, {2, 3}, {2, 5}};
        int[][] points = new int[][]{{2, 1}, {1, 4}};
        int[] expected = new int[]{2, 1};

        int[] actual = solution.countRectangles(rectangles, points);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  rectangles = [[1,1],[2,2],[3,3]], points = [[1,3],[1,1]]
        // Output: [1,3]
        int[][] rectangles = new int[][]{{1, 1}, {2, 2}, {3, 3}};
        int[][] points = new int[][]{{1, 3}, {1, 1}};
        int[] expected = new int[]{1, 3};

        int[] actual = solution.countRectangles(rectangles, points);

        assertArrayEquals(expected, actual);
    }
}
