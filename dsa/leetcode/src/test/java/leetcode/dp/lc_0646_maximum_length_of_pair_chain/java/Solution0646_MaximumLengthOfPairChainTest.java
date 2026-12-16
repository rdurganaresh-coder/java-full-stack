package leetcode.dp.lc_0646_maximum_length_of_pair_chain.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0646_MaximumLengthOfPairChain}.
 * Problem: Maximum Length of Pair Chain - https://leetcode.com/problems/maximum-length-of-pair-chain/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution0646_MaximumLengthOfPairChainTest {

    private final Solution0646_MaximumLengthOfPairChain solution = new Solution0646_MaximumLengthOfPairChain();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  pairs = [[1,2],[2,3],[3,4]]
        // Output: 2
        int[][] pairs = new int[][]{{1, 2}, {2, 3}, {3, 4}};
        int expected = 2;

        int actual = solution.findLongestChain(pairs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  pairs = [[1,2],[7,8],[4,5]]
        // Output: 3
        int[][] pairs = new int[][]{{1, 2}, {7, 8}, {4, 5}};
        int expected = 3;

        int actual = solution.findLongestChain(pairs);

        assertEquals(expected, actual);
    }
}
