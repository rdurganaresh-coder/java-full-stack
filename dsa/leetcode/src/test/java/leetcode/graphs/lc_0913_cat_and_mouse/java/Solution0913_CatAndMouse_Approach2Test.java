package leetcode.graphs.lc_0913_cat_and_mouse.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0913_CatAndMouse_Approach2}.
 * Problem: Cat and Mouse - https://leetcode.com/problems/cat-and-mouse/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0913_CatAndMouse_Approach2Test {

    private final Solution0913_CatAndMouse_Approach2 solution = new Solution0913_CatAndMouse_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  graph = [[2,5],[3],[0,4,5],[1,4,5],[2,3],[0,2,3]]
        // Output: 0
        int[][] graph = new int[][]{{2, 5}, {3}, {0, 4, 5}, {1, 4, 5}, {2, 3}, {0, 2, 3}};
        int expected = 0;

        int actual = solution.catMouseGame(graph);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  graph = [[1,3],[0],[3],[0,2]]
        // Output: 1
        int[][] graph = new int[][]{{1, 3}, {0}, {3}, {0, 2}};
        int expected = 1;

        int actual = solution.catMouseGame(graph);

        assertEquals(expected, actual);
    }
}
