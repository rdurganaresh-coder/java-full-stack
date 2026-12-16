package leetcode.graphs.lc_0399_evaluate_division.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0399_EvaluateDivision}.
 * Problem: Evaluate Division - https://leetcode.com/problems/evaluate-division/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0399_EvaluateDivisionTest {

    private final Solution0399_EvaluateDivision solution = new Solution0399_EvaluateDivision();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  equations = [["a","b"],["b","c"]], values = [2.0,3.0], queries = [["a","c"],["b","a"],["a","e"],["a","a"],["x","x"]]
        // Output: [6.00000,0.50000,-1.00000,1.00000,-1.00000]
        List<List<String>> equations = new ArrayList<>(List.of(List.of("a", "b"), List.of("b", "c")));
        double[] values = new double[]{2.0, 3.0};
        List<List<String>> queries = new ArrayList<>(List.of(List.of("a", "c"), List.of("b", "a"), List.of("a", "e"), List.of("a", "a"), List.of("x", "x")));
        double[] expected = new double[]{6.0, 0.5, -1.0, 1.0, -1.0};

        double[] actual = solution.calcEquation(equations, values, queries);

        assertArrayEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  equations = [["a","b"],["b","c"],["bc","cd"]], values = [1.5,2.5,5.0], queries = [["a","c"],["c","b"],["bc","cd"],["cd","bc"]]
        // Output: [3.75000,0.40000,5.00000,0.20000]
        List<List<String>> equations = new ArrayList<>(List.of(List.of("a", "b"), List.of("b", "c"), List.of("bc", "cd")));
        double[] values = new double[]{1.5, 2.5, 5.0};
        List<List<String>> queries = new ArrayList<>(List.of(List.of("a", "c"), List.of("c", "b"), List.of("bc", "cd"), List.of("cd", "bc")));
        double[] expected = new double[]{3.75, 0.4, 5.0, 0.2};

        double[] actual = solution.calcEquation(equations, values, queries);

        assertArrayEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  equations = [["a","b"]], values = [0.5], queries = [["a","b"],["b","a"],["a","c"],["x","y"]]
        // Output: [0.50000,2.00000,-1.00000,-1.00000]
        List<List<String>> equations = new ArrayList<>(List.of(List.of("a", "b")));
        double[] values = new double[]{0.5};
        List<List<String>> queries = new ArrayList<>(List.of(List.of("a", "b"), List.of("b", "a"), List.of("a", "c"), List.of("x", "y")));
        double[] expected = new double[]{0.5, 2.0, -1.0, -1.0};

        double[] actual = solution.calcEquation(equations, values, queries);

        assertArrayEquals(expected, actual, 1e-5);
    }
}
