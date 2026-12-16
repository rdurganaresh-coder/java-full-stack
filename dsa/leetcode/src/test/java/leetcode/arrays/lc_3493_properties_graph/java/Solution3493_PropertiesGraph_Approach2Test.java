package leetcode.arrays.lc_3493_properties_graph.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3493_PropertiesGraph_Approach2}.
 * Problem: Properties Graph - https://leetcode.com/problems/properties-graph/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3493_PropertiesGraph_Approach2Test {

    private final Solution3493_PropertiesGraph_Approach2 solution = new Solution3493_PropertiesGraph_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  properties = [[1,2],[1,1],[3,4],[4,5],[5,6],[7,7]], k = 1
        // Output: 3
        int[][] properties = new int[][]{{1, 2}, {1, 1}, {3, 4}, {4, 5}, {5, 6}, {7, 7}};
        int k = 1;
        int expected = 3;

        int actual = solution.numberOfComponents(properties, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  properties = [[1,2,3],[2,3,4],[4,3,5]], k = 2
        // Output: 1
        int[][] properties = new int[][]{{1, 2, 3}, {2, 3, 4}, {4, 3, 5}};
        int k = 2;
        int expected = 1;

        int actual = solution.numberOfComponents(properties, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  properties = [[1,1],[1,1]], k = 2
        // Output: 2
        int[][] properties = new int[][]{{1, 1}, {1, 1}};
        int k = 2;
        int expected = 2;

        int actual = solution.numberOfComponents(properties, k);

        assertEquals(expected, actual);
    }
}
