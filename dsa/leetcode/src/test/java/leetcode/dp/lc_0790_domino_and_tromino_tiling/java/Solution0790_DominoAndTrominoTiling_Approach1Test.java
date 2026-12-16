package leetcode.dp.lc_0790_domino_and_tromino_tiling.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0790_DominoAndTrominoTiling_Approach1}.
 * Problem: Domino and Tromino Tiling - https://leetcode.com/problems/domino-and-tromino-tiling/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0790_DominoAndTrominoTiling_Approach1Test {

    private final Solution0790_DominoAndTrominoTiling_Approach1 solution = new Solution0790_DominoAndTrominoTiling_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3
        // Output: 5
        int n = 3;
        int expected = 5;

        int actual = solution.numTilings(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1
        // Output: 1
        int n = 1;
        int expected = 1;

        int actual = solution.numTilings(n);

        assertEquals(expected, actual);
    }
}
