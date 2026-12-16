package leetcode.dp.lc_1039_minimum_score_triangulation_of_polygon.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1039_MinimumScoreTriangulationOfPolygon_Approach1}.
 * Problem: Minimum Score Triangulation of Polygon - https://leetcode.com/problems/minimum-score-triangulation-of-polygon/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1039_MinimumScoreTriangulationOfPolygon_Approach1Test {

    private final Solution1039_MinimumScoreTriangulationOfPolygon_Approach1 solution = new Solution1039_MinimumScoreTriangulationOfPolygon_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  values = [1,2,3]
        // Output: 6
        int[] values = new int[]{1, 2, 3};
        int expected = 6;

        int actual = solution.minScoreTriangulation(values);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  values = [3,7,4,5]
        // Output: 144
        int[] values = new int[]{3, 7, 4, 5};
        int expected = 144;

        int actual = solution.minScoreTriangulation(values);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  values = [1,3,1,4,1,5]
        // Output: 13
        int[] values = new int[]{1, 3, 1, 4, 1, 5};
        int expected = 13;

        int actual = solution.minScoreTriangulation(values);

        assertEquals(expected, actual);
    }
}
