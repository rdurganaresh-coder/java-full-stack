package leetcode.trees.lc_1377_frog_position_after_t_seconds.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1377_FrogPositionAfterTSeconds_Approach2}.
 * Problem: Frog Position After T Seconds - https://leetcode.com/problems/frog-position-after-t-seconds/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1377_FrogPositionAfterTSeconds_Approach2Test {

    private final Solution1377_FrogPositionAfterTSeconds_Approach2 solution = new Solution1377_FrogPositionAfterTSeconds_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 7, edges = [[1,2],[1,3],[1,7],[2,4],[2,6],[3,5]], t = 2, target = 4
        // Output: 0.16666666666666666
        int n = 7;
        int[][] edges = new int[][]{{1, 2}, {1, 3}, {1, 7}, {2, 4}, {2, 6}, {3, 5}};
        int t = 2;
        int target = 4;
        double expected = 0.16666666666666666;

        double actual = solution.frogPosition(n, edges, t, target);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 7, edges = [[1,2],[1,3],[1,7],[2,4],[2,6],[3,5]], t = 1, target = 7
        // Output: 0.3333333333333333
        int n = 7;
        int[][] edges = new int[][]{{1, 2}, {1, 3}, {1, 7}, {2, 4}, {2, 6}, {3, 5}};
        int t = 1;
        int target = 7;
        double expected = 0.3333333333333333;

        double actual = solution.frogPosition(n, edges, t, target);

        assertEquals(expected, actual, 1e-5);
    }
}
