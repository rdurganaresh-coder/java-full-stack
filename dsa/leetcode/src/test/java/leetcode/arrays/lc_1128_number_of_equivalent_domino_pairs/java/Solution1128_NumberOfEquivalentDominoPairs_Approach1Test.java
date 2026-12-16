package leetcode.arrays.lc_1128_number_of_equivalent_domino_pairs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1128_NumberOfEquivalentDominoPairs_Approach1}.
 * Problem: Number of Equivalent Domino Pairs - https://leetcode.com/problems/number-of-equivalent-domino-pairs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1128_NumberOfEquivalentDominoPairs_Approach1Test {

    private final Solution1128_NumberOfEquivalentDominoPairs_Approach1 solution = new Solution1128_NumberOfEquivalentDominoPairs_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  dominoes = [[1,2],[2,1],[3,4],[5,6]]
        // Output: 1
        int[][] dominoes = new int[][]{{1, 2}, {2, 1}, {3, 4}, {5, 6}};
        int expected = 1;

        int actual = solution.numEquivDominoPairs(dominoes);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  dominoes = [[1,2],[1,2],[1,1],[1,2],[2,2]]
        // Output: 3
        int[][] dominoes = new int[][]{{1, 2}, {1, 2}, {1, 1}, {1, 2}, {2, 2}};
        int expected = 3;

        int actual = solution.numEquivDominoPairs(dominoes);

        assertEquals(expected, actual);
    }
}
