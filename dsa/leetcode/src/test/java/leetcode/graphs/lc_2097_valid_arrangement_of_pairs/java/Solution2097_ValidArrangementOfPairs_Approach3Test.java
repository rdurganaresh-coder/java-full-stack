package leetcode.graphs.lc_2097_valid_arrangement_of_pairs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2097_ValidArrangementOfPairs_Approach3}.
 * Problem: Valid Arrangement of Pairs - https://leetcode.com/problems/valid-arrangement-of-pairs/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution2097_ValidArrangementOfPairs_Approach3Test {

    private final Solution2097_ValidArrangementOfPairs_Approach3 solution = new Solution2097_ValidArrangementOfPairs_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  pairs = [[5,1],[4,5],[11,9],[9,4]]
        // Output: [[11,9],[9,4],[4,5],[5,1]]
        int[][] pairs = new int[][]{{5, 1}, {4, 5}, {11, 9}, {9, 4}};
        int[][] expected = new int[][]{{11, 9}, {9, 4}, {4, 5}, {5, 1}};

        int[][] actual = solution.validArrangement(pairs);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  pairs = [[1,3],[3,2],[2,1]]
        // Output: [[1,3],[3,2],[2,1]]
        int[][] pairs = new int[][]{{1, 3}, {3, 2}, {2, 1}};
        int[][] expected = new int[][]{{1, 3}, {3, 2}, {2, 1}};

        int[][] actual = solution.validArrangement(pairs);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  pairs = [[1,2],[1,3],[2,1]]
        // Output: [[1,2],[2,1],[1,3]]
        int[][] pairs = new int[][]{{1, 2}, {1, 3}, {2, 1}};
        int[][] expected = new int[][]{{1, 2}, {2, 1}, {1, 3}};

        int[][] actual = solution.validArrangement(pairs);

        assertArrayEquals(expected, actual);
    }
}
