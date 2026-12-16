package leetcode.arrays.lc_2685_count_the_number_of_complete_components.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2685_CountTheNumberOfCompleteComponents_Approach3}.
 * Problem: Count the Number of Complete Components - https://leetcode.com/problems/count-the-number-of-complete-components/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2685_CountTheNumberOfCompleteComponents_Approach3Test {

    private final Solution2685_CountTheNumberOfCompleteComponents_Approach3 solution = new Solution2685_CountTheNumberOfCompleteComponents_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 6, edges = [[0,1],[0,2],[1,2],[3,4]]
        // Output: 3
        int n = 6;
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {1, 2}, {3, 4}};
        int expected = 3;

        int actual = solution.countCompleteComponents(n, edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 6, edges = [[0,1],[0,2],[1,2],[3,4],[3,5]]
        // Output: 1
        int n = 6;
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {1, 2}, {3, 4}, {3, 5}};
        int expected = 1;

        int actual = solution.countCompleteComponents(n, edges);

        assertEquals(expected, actual);
    }
}
