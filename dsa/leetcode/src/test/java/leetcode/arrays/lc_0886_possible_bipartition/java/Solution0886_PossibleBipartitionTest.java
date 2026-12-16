package leetcode.arrays.lc_0886_possible_bipartition.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0886_PossibleBipartition}.
 * Problem: Possible Bipartition - https://leetcode.com/problems/possible-bipartition/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0886_PossibleBipartitionTest {

    private final Solution0886_PossibleBipartition solution = new Solution0886_PossibleBipartition();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, dislikes = [[1,2],[1,3],[2,4]]
        // Output: true
        int n = 4;
        int[][] dislikes = new int[][]{{1, 2}, {1, 3}, {2, 4}};
        boolean expected = true;

        boolean actual = solution.possibleBipartition(n, dislikes);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, dislikes = [[1,2],[1,3],[2,3]]
        // Output: false
        int n = 3;
        int[][] dislikes = new int[][]{{1, 2}, {1, 3}, {2, 3}};
        boolean expected = false;

        boolean actual = solution.possibleBipartition(n, dislikes);

        assertEquals(expected, actual);
    }
}
