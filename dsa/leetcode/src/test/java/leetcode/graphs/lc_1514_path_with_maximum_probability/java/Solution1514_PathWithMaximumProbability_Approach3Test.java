package leetcode.graphs.lc_1514_path_with_maximum_probability.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1514_PathWithMaximumProbability_Approach3}.
 * Problem: Path with Maximum Probability - https://leetcode.com/problems/path-with-maximum-probability/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1514_PathWithMaximumProbability_Approach3Test {

    private final Solution1514_PathWithMaximumProbability_Approach3 solution = new Solution1514_PathWithMaximumProbability_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, edges = [[0,1],[1,2],[0,2]], succProb = [0.5,0.5,0.2], start = 0, end = 2
        // Output: 0.25000
        int n = 3;
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {0, 2}};
        double[] succProb = new double[]{0.5, 0.5, 0.2};
        int start = 0;
        int end = 2;
        double expected = 0.25;

        double actual = solution.maxProbability(n, edges, succProb, start, end);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, edges = [[0,1],[1,2],[0,2]], succProb = [0.5,0.5,0.3], start = 0, end = 2
        // Output: 0.30000
        int n = 3;
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {0, 2}};
        double[] succProb = new double[]{0.5, 0.5, 0.3};
        int start = 0;
        int end = 2;
        double expected = 0.3;

        double actual = solution.maxProbability(n, edges, succProb, start, end);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 3, edges = [[0,1]], succProb = [0.5], start = 0, end = 2
        // Output: 0.00000
        int n = 3;
        int[][] edges = new int[][]{{0, 1}};
        double[] succProb = new double[]{0.5};
        int start = 0;
        int end = 2;
        double expected = 0.0;

        double actual = solution.maxProbability(n, edges, succProb, start, end);

        assertEquals(expected, actual, 1e-5);
    }
}
