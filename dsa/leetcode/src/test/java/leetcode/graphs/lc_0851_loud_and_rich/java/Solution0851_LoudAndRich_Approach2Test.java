package leetcode.graphs.lc_0851_loud_and_rich.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0851_LoudAndRich_Approach2}.
 * Problem: Loud and Rich - https://leetcode.com/problems/loud-and-rich/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0851_LoudAndRich_Approach2Test {

    private final Solution0851_LoudAndRich_Approach2 solution = new Solution0851_LoudAndRich_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  richer = [[1,0],[2,1],[3,1],[3,7],[4,3],[5,3],[6,3]], quiet = [3,2,5,4,6,1,7,0]
        // Output: [5,5,2,5,4,5,6,7]
        int[][] richer = new int[][]{{1, 0}, {2, 1}, {3, 1}, {3, 7}, {4, 3}, {5, 3}, {6, 3}};
        int[] quiet = new int[]{3, 2, 5, 4, 6, 1, 7, 0};
        int[] expected = new int[]{5, 5, 2, 5, 4, 5, 6, 7};

        int[] actual = solution.loudAndRich(richer, quiet);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  richer = [], quiet = [0]
        // Output: [0]
        int[][] richer = new int[][]{};
        int[] quiet = new int[]{0};
        int[] expected = new int[]{0};

        int[] actual = solution.loudAndRich(richer, quiet);

        assertArrayEquals(expected, actual);
    }
}
