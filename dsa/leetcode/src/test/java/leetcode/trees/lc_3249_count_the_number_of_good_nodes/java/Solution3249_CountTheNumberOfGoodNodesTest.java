package leetcode.trees.lc_3249_count_the_number_of_good_nodes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3249_CountTheNumberOfGoodNodes}.
 * Problem: Count the Number of Good Nodes - https://leetcode.com/problems/count-the-number-of-good-nodes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3249_CountTheNumberOfGoodNodesTest {

    private final Solution3249_CountTheNumberOfGoodNodes solution = new Solution3249_CountTheNumberOfGoodNodes();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [[0,1],[0,2],[1,3],[1,4],[2,5],[2,6]]
        // Output: 7
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {1, 3}, {1, 4}, {2, 5}, {2, 6}};
        int expected = 7;

        int actual = solution.countGoodNodes(edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [[0,1],[1,2],[2,3],[3,4],[0,5],[1,6],[2,7],[3,8]]
        // Output: 6
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 4}, {0, 5}, {1, 6}, {2, 7}, {3, 8}};
        int expected = 6;

        int actual = solution.countGoodNodes(edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  edges = [[0,1],[1,2],[1,3],[1,4],[0,5],[5,6],[6,7],[7,8],[0,9],[9,10],[9,12],[10,11]]
        // Output: 12
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {1, 3}, {1, 4}, {0, 5}, {5, 6}, {6, 7}, {7, 8}, {0, 9}, {9, 10}, {9, 12}, {10, 11}};
        int expected = 12;

        int actual = solution.countGoodNodes(edges);

        assertEquals(expected, actual);
    }
}
